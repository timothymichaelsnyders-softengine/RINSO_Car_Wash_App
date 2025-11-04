package com.example.rinso.data;

import com.example.rinso.models.Booking;

import java.util.ArrayList;
import java.util.List;

public class MockBookingRepository implements BookingRepository {

    private static final List<Booking> activeBookings = new ArrayList<>();

    @Override
    public void addBooking(Booking booking) {
        activeBookings.add(booking);
    }

    @Override
    public List<Booking> getActiveBookings() {
        return new ArrayList<>(activeBookings); // Return a copy to prevent external modification
    }
}
