package com.example.rinso;

import android.content.Intent;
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

import com.example.rinso.adapters.BookingAdapter;
import com.example.rinso.data.BookingRepository;
import com.example.rinso.data.CarRepository;
import com.example.rinso.data.RepositoryProvider;
import com.example.rinso.models.Car;
import com.example.rinso.models.Booking;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.example.rinso.activities.NewBookingActivity;

public class BookingsFragment extends androidx.fragment.app.Fragment {

    private static final int NEW_BOOKING_REQUEST_CODE = 1001;

    private RecyclerView activeBookingsRecyclerView;
    private RecyclerView previousBookingsRecyclerView;
    private BookingAdapter activeBookingsAdapter;
    private BookingAdapter previousBookingsAdapter;
    private List<Car> carList = new ArrayList<>();
    private BookingRepository bookingRepository;
    private CarRepository carRepository;
    private Session session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bookingRepository = RepositoryProvider.getBookingRepository();
        carRepository = RepositoryProvider.getCarRepository(getContext());
        session = new Session(getContext());

        // Initialize views
        Button newBookingButton = view.findViewById(R.id.new_booking_button);
        activeBookingsRecyclerView = view.findViewById(R.id.recycler_view_active_bookings);
        previousBookingsRecyclerView = view.findViewById(R.id.recycler_view_previous_bookings);

        // Set LayoutManagers
        activeBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        previousBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize adapters
        activeBookingsAdapter = new BookingAdapter(new ArrayList<>());
        previousBookingsAdapter = new BookingAdapter(new ArrayList<>());
        activeBookingsRecyclerView.setAdapter(activeBookingsAdapter);
        previousBookingsRecyclerView.setAdapter(previousBookingsAdapter);

        // Setup Listeners
        newBookingButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), NewBookingActivity.class);
            startActivityForResult(intent, NEW_BOOKING_REQUEST_CODE);
        });

        loadActiveBookings();
        loadPreviousBookings();
        new LoadCarsTask().execute(); // Load cars initially
    }

    @Override
    public void onResume() {
        super.onResume();
        loadActiveBookings(); // Refresh bookings when fragment resumes
        loadPreviousBookings();
        new LoadCarsTask().execute(); // Refresh car list
    }

    private void loadActiveBookings() {
        List<Booking> bookings = bookingRepository.getActiveBookings();
        activeBookingsAdapter.updateBookings(bookings);
        if (bookings.isEmpty()) {
            Toast.makeText(getContext(), "No active bookings found.", Toast.LENGTH_SHORT).show();
            android.util.Log.d("BookingsFragment", "No active bookings found.");
        } else {
            android.util.Log.d("BookingsFragment", "Active bookings found: " + bookings.size());
        }
    }

    private void loadPreviousBookings() {
        // TODO: Implement this method to load previous bookings
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == NEW_BOOKING_REQUEST_CODE && resultCode == getActivity().RESULT_OK) {
            loadActiveBookings(); // Reload bookings after a new one is added
        }
    }

    private class LoadCarsTask extends android.os.AsyncTask<Void, Void, List<Car>> {

        @Override
        protected List<Car> doInBackground(Void... voids) {
            return carRepository.getCars(session.getPhoneNumber());
        }

        @Override
        protected void onPostExecute(List<Car> cars) {
            super.onPostExecute(cars);
            carList = cars;
            // You might want to do something with the carList here, e.g., update a UI element
        }
    }
}
