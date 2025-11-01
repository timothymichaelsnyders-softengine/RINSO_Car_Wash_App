package com.example.rinso;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// TODO: Connect this fragment to the backend to fetch and display the logged-in user's data and car list.
public class ProfileFragment extends Fragment {

    private TextView userFullName, userPhoneNumber;
    private RecyclerView myCarsRecyclerView;

    private Session session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //session variable
        session = new Session(view.getContext());

        // Initialize views
        userFullName = view.findViewById(R.id.user_full_name);
        userPhoneNumber = view.findViewById(R.id.user_phone_number);
        myCarsRecyclerView = view.findViewById(R.id.recycler_view_my_cars);
        Button updateProfileButton = view.findViewById(R.id.update_profile_button);
        Button addCarButton = view.findViewById(R.id.add_car_button);

        if (session.getRole().equals("admin")) {
            addCarButton.setVisibility(View.VISIBLE);
        } else {
            addCarButton.setVisibility(View.GONE);
        }

        // Setup RecyclerView
        myCarsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Setup Listeners
        updateProfileButton.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Update functionality not implemented yet.", Toast.LENGTH_SHORT).show();

        });
        addCarButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), com.example.rinso.activities.AddCarActivity.class);
            startActivity(intent);
        });

        Button logoutButton = view.findViewById(R.id.logout_button);
        logoutButton.setOnClickListener(v -> {
            session.setLoggedIn(false);
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            startActivity(intent);
            getActivity().finish();
        });

        // User data and car list will be fetched and displayed here once backend is ready.
        userFullName.setText(session.getUserName());
        userPhoneNumber.setText(session.getPhoneNumber());

    }
}
