package com.example.rinso;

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

// TODO: Connect this fragment to the backend to fetch and display a list of services.
public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    TextView greetingText;
    Session session;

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
        java.util.ArrayList<com.example.rinso.model.Service> serviceList = new java.util.ArrayList<>();
        serviceList.add(new com.example.rinso.model.Service("Minute Man"));
        serviceList.add(new com.example.rinso.model.Service("Splash Savvy"));
        serviceList.add(new com.example.rinso.model.Service("Date Night"));
        serviceList.add(new com.example.rinso.model.Service("D.N With Flowers"));

        ServiceAdapter serviceAdapter = new ServiceAdapter(serviceList);
        recyclerView.setAdapter(serviceAdapter);
    }
}
