package com.rinso.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rinso.app.R;
import com.rinso.app.activities.NewBookingActivity;
import com.rinso.app.adapters.ActiveBookingAdapter;
import com.rinso.app.adapters.PreviousBookingAdapter;
import com.rinso.app.data.Booking;

import java.util.ArrayList;
import java.util.List;

public class BookingsFragment extends Fragment {

    private Button newBookingButton;
    private RecyclerView activeBookingsRecyclerView;
    private RecyclerView previousBookingsRecyclerView;
    private ActiveBookingAdapter activeBookingAdapter;
    private PreviousBookingAdapter previousBookingAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookings, container, false);

        newBookingButton = view.findViewById(R.id.new_booking_button);
        activeBookingsRecyclerView = view.findViewById(R.id.active_bookings_recycler_view);
        previousBookingsRecyclerView = view.findViewById(R.id.previous_bookings_recycler_view);

        newBookingButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), NewBookingActivity.class);
            startActivity(intent);
        });

        // Setup Active Bookings RecyclerView
        activeBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        List<Booking> activeBookings = new ArrayList<>();
        activeBookings.add(new Booking("Minute Man", "Queuing"));
        activeBookingAdapter = new ActiveBookingAdapter(activeBookings);
        activeBookingsRecyclerView.setAdapter(activeBookingAdapter);

        // Setup Previous Bookings RecyclerView
        previousBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        List<Booking> previousBookings = new ArrayList<>();
        previousBookings.add(new Booking("Splash Savvy", "Completed"));
        previousBookings.add(new Booking("Date Night", "Completed"));
        previousBookingAdapter = new PreviousBookingAdapter(previousBookings);
        previousBookingsRecyclerView.setAdapter(previousBookingAdapter);

        return view;
    }
}