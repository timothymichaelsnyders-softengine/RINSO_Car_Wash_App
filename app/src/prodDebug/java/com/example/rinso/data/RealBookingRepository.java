package com.example.rinso.data;

import com.example.rinso.models.Booking;

import java.util.ArrayList;
import java.util.List;

public class RealBookingRepository implements BookingRepository {

    @Override
    public void addBooking(Booking booking) {
        // TODO: Implement actual REST API call to add booking
        System.out.println("RealBookingRepository: Adding booking (not yet implemented): " + booking.toString());
    }

    @Override
    public List<Booking> getActiveBookings() {
        // TODO: Implement actual REST API call to get active bookings
        System.out.println("RealBookingRepository: Getting active bookings (not yet implemented)");
        return new ArrayList<>(); // Return empty list for now
    }
}
