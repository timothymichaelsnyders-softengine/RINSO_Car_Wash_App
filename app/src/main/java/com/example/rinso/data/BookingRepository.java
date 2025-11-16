package com.example.rinso.data;

import com.example.rinso.models.Booking;

import java.util.List;

public interface BookingRepository {
    void addBooking(Booking booking);
    List<Booking> getActiveBookings();
    // Potentially other methods like getPastBookings, cancelBooking, etc.
}
