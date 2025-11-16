package com.example.rinso;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rinso.interfaces.HomeRecyclerViewInterface;
import com.example.rinso.model.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// TODO: Connect this fragment to the backend to fetch and display a list of services.
public class HomeFragment extends Fragment implements HomeRecyclerViewInterface {

    private RecyclerView recyclerView;
    TextView greetingText;
    Session session;

    private ConnectionClass connectionClass;
    private Connection con;
    private String str;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        session = new Session(view.getContext());

        connectionClass = new ConnectionClass();
        connect(); // get the context from the View.

        /**
         * Set the user's name in the Greeting text using sharedPreferences - session variable!
         */
        greetingText = view.findViewById(R.id.greeting_text);
        if( session.getUserName().isBlank() ) {
            greetingText.setText("Welcome back!");
        } else {
        String x = "Hey, " + session.getUserName();
        Log.d(">>> Session UserName: ", session.getUserName());
            greetingText.setText(x);
        }

        recyclerView = view.findViewById(R.id.recycler_view_services);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Create a static list of services to match the Figma design
        // put the stuff for choosing a service here...
        /*
        java.util.ArrayList<com.example.rinso.model.Service> serviceList = new java.util.ArrayList<>();
        serviceList.add(new com.example.rinso.model.Service("Minute Man"));
        serviceList.add(new com.example.rinso.model.Service("Splash Savvy"));
        serviceList.add(new com.example.rinso.model.Service("Date Night"));
        serviceList.add(new com.example.rinso.model.Service("D.N With Flowers"));
        */

        // ServiceAdapter serviceAdapter = new ServiceAdapter(serviceList);
        ServiceAdapter serviceAdapter1 = new ServiceAdapter(getServices(), this); //this is the interface HomeRecyclerViewInterface
        recyclerView.setAdapter(serviceAdapter1);
    }

    private ArrayList<Service> getServices() {
        con = connectionClass.CONN();
        Statement stmt = null;
        ArrayList<Service> serviceList = new ArrayList<>();
        String query = "SELECT * FROM services";

        try {
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id");
                String name= rs.getString("name");
                double price = rs.getDouble("price");
                double loyalty_points = rs.getDouble("loyalty_points_surplus");
                String description = rs.getString("description");

                 Service s = new Service(id, name, price, loyalty_points, description);
//                Service s = new Service(name);
                serviceList.add(s);
                // String hashedPassword = rs.getString("password");
                Log.e("~~~~~~~~~~ Variable -> name: ", name);
                Log.e("~~~~~~~~~~ Variable -> description: ", description);
                Log.e("~~~~~~~~~~ Variable -> price: ", String.valueOf(price));
                Log.e("~~~~~~~~~~ Variable -> loyalty_points: ", String.valueOf(loyalty_points));
            }
        } catch (Exception e ) {
            e.printStackTrace();
        } finally {
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return serviceList;
    }

    /**
     * Initial connection when screen loads
     */
    public void connect() {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(() -> {
            try {
                con = connectionClass.CONN();
                if( con == null ) {
                    str = "Error in connection with MySQL Server!";
                } else {
                    str = "Connected with MySQL Server!";
                }
            } catch(Exception e) {
                throw new RuntimeException();
            }
        });
    }

    @Override
    public void onItemClick(int position) {
        Intent intent = new Intent(getActivity(), ServiceBookingActivity.class);


        intent.putExtra("id", getServices().get(position).getId());
        intent.putExtra("service_name", getServices().get(position).getName());
        intent.putExtra("service_price", getServices().get(position).getPrice());
        intent.putExtra("service_loyalty_points", getServices().get(position).getLoyalty_points());
        intent.putExtra("service_description", getServices().get(position).getDescription());

        startActivity(intent);

    }
}
