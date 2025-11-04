package com.example.rinso;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rinso.interfaces.BookingRecyclerViewInterface;
import com.example.rinso.model.Booking;
import com.example.rinso.model.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// TODO: Connect this fragment to the backend to fetch and display active and previous bookings.
public class BookingsFragment extends Fragment implements BookingRecyclerViewInterface {

    private RecyclerView activeBookingsRecyclerView;
    private RecyclerView previousBookingsRecyclerView;

    private ConnectionClass connectionClass;
    private Connection con;
    private String str;

    private Session session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        connectionClass = new ConnectionClass();
        connect(); // get the context from the View.

        session = new Session(view.getContext());

        // Initialize views
        Button newBookingButton = view.findViewById(R.id.new_booking_button);
        activeBookingsRecyclerView = view.findViewById(R.id.recycler_view_active_bookings);
        previousBookingsRecyclerView = view.findViewById(R.id.recycler_view_previous_bookings);

        // Set LayoutManagers
        activeBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        previousBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Setup Listeners
        newBookingButton.setOnClickListener(v -> {
            Toast.makeText(getContext(), "New Booking screen not implemented yet.", Toast.LENGTH_SHORT).show();
        });

        // Data will be fetched and adapters will be set here once backend is ready.
        BookingAdapter activeBookingsAdapter = new BookingAdapter(getActiveBookings(), this);
        activeBookingsRecyclerView.setAdapter(activeBookingsAdapter);

        BookingAdapter previousBookingsAdapter = new BookingAdapter(getPreviousBookings(), this);
        previousBookingsRecyclerView.setAdapter(previousBookingsAdapter);
    }

    private ArrayList<Booking> getPreviousBookings() {
        con = connectionClass.CONN();
        Statement stmt = null;
        ArrayList<Booking> activeBookings = new ArrayList<>();
        String query = "SELECT * FROM bookings WHERE status = 'CANCELLED' AND client_name = '" + session.getUserName() + "'";

        try {
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id");
                String name= rs.getString("service_name");
                String date = rs.getString("date");
                String status = rs.getString("status");

                Booking b = new Booking(id, name, status, date);
                activeBookings.add(b);
                // String hashedPassword = rs.getString("password");
                Log.e("~~~~~~~~~~ Variable -> BOOKING ID: ", String.valueOf(id));
                Log.e("~~~~~~~~~~ Variable -> name: ", name);
                Log.e("~~~~~~~~~~ Variable -> Booking date: ", date);
                Log.e("~~~~~~~~~~ Variable -> status: ", status);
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
        return activeBookings;
    }

    private ArrayList<Booking> getActiveBookings() {
        con = connectionClass.CONN();
        Statement stmt = null;
        ArrayList<Booking> activeBookings = new ArrayList<>();
        String query = "SELECT * FROM bookings WHERE status = 'ACTIVE' AND client_name = '" + session.getUserName() + "'";

        try {
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id");
                String name= rs.getString("service_name");
                String date = rs.getString("date");
                String status = rs.getString("status");

                Booking b = new Booking(id, name, status, date);
                activeBookings.add(b);
                // String hashedPassword = rs.getString("password");
                Log.e("~~~~~~~~~~ Variable -> BOOKING ID: ", String.valueOf(id));
                Log.e("~~~~~~~~~~ Variable -> name: ", name);
                Log.e("~~~~~~~~~~ Variable -> Booking date: ", date);
                Log.e("~~~~~~~~~~ Variable -> status: ", status);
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
        return activeBookings;
    }

    /**
     * Initial connection when screen loads
     */
    @SuppressLint("NewApi")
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
        Intent intent = new Intent(getActivity(), BookingQrScaning.class);

        intent.putExtra("id", getActiveBookings().get(position).getId()); // this will be used to change the status of the booking when the QR code is scanned by ADMIN
        intent.putExtra("service_name", getActiveBookings().get(position).getServiceName());
        intent.putExtra("date", getActiveBookings().get(position).getDate());
        intent.putExtra("status", getActiveBookings().get(position).getStatus());

        startActivity(intent);
    }
}
