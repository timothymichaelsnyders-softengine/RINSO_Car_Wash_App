package com.example.rinso;

import android.os.Bundle;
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

// TODO: Connect this fragment to the backend to fetch and display active and previous bookings.
public class BookingsFragment extends Fragment {

    private RecyclerView activeBookingsRecyclerView;
    private RecyclerView previousBookingsRecyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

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
    }
}
