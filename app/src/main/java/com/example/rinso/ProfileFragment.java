package com.example.rinso;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// TODO: Connect this fragment to the backend to fetch and display the logged-in user's data and car list.
public class ProfileFragment extends Fragment {

    private static final String TAG = "ProfileFragment";

    private TextView userFullName, userPhoneNumber;
    private RecyclerView myCarsRecyclerView;

    private Session session;
    private boolean updateStatus = false;

    // Declare some variables:
    private ConnectionClass connectionClass;
    private Connection con;
    private String str;
    private PreparedStatement pst;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // establish DB connection
        connectionClass = new ConnectionClass();
        connect();

        //session variable
        session = new Session(view.getContext());

        // Initialize views
        userFullName = view.findViewById(R.id.user_full_name);
        userPhoneNumber = view.findViewById(R.id.user_phone_number);
        myCarsRecyclerView = view.findViewById(R.id.recycler_view_my_cars);
        Button updateProfileButton = view.findViewById(R.id.update_profile_button);
        Button addCarButton = view.findViewById(R.id.add_car_button);

        updateProfileButton.setTextColor(Color.WHITE);

        // Setup RecyclerView
        myCarsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // User data and car list will be fetched and displayed here once backend is ready.
        userFullName.setText(session.getUserName());
        userPhoneNumber.setText(session.getPhoneNumber());

        // Setup Listeners
        updateProfileButton.setOnClickListener(v -> {

            // safety checks
            if( userFullName.getText().toString().isEmpty() || userPhoneNumber.getText().toString().isEmpty() ) {
                Toast.makeText(getContext(), "Please fill in all fields.", Toast.LENGTH_SHORT).show();
                return;
            }

            if( !Utilities.isValidSouthAfricanPhoneNumber(userPhoneNumber.getText().toString()) ) {
                Toast.makeText(getContext(), "Please enter a valid South African mobile number.", Toast.LENGTH_SHORT).show();
                return;
            }

            updateStatus = updateProfile(userFullName.getText().toString(), userPhoneNumber.getText().toString());
            if( updateStatus ) {
                Toast.makeText(getContext(), "Profile updated successfully.", Toast.LENGTH_SHORT).show();
                session.setUsername(userFullName.getText().toString());
                session.setPhoneNumber(userPhoneNumber.getText().toString());
                // Just a comment to test git
            } else {
                Toast.makeText(getContext(), "Oops, something went wrong. Please try again later.", Toast.LENGTH_SHORT).show();
            }
        });
        addCarButton.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Add New Car screen not implemented yet.", Toast.LENGTH_SHORT).show();
        });

    }

    private boolean updateProfile(String name, String mobileNumber) {
        try {
            con = connectionClass.CONN();
            pst = con.prepareStatement("UPDATE users SET name = ?, contact_number = ? WHERE name = '" + session.getUserName() + "'");
            pst.setString(1, name);
            pst.setString(2, mobileNumber);

            int rowAffected = pst.executeUpdate();
            // check if query was successfully executed!
            if( rowAffected > 0 ) {
                System.out.println("Update successful.");
                Log.i(TAG, "Update successful.");
                return true;
            } else {
                System.err.println("Error in syntax.");
                Log.e(TAG, "Error in syntax.");
                return false;
            }
        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleProfile: Error updating users table.");
        }
        return false;
    }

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

}
