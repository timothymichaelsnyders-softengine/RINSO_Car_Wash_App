package com.example.rinso.data;

import android.content.Context;

public class RepositoryProvider {
    private static BookingRepository bookingRepository;
    private static CarRepository carRepository;
    private static UserRepository userRepository;

    public static BookingRepository getBookingRepository() {
        if (bookingRepository == null) {
            try {
                Class<?> repoClass = Class.forName("com.example.rinso.data.MockBookingRepository");
                bookingRepository = (BookingRepository) repoClass.newInstance();
            } catch (Exception e) {
                System.err.println("Could not instantiate MockBookingRepository, falling back to a dummy. Error: " + e.getMessage());
                bookingRepository = new BookingRepository() {
                    @Override
                    public void addBooking(com.example.rinso.models.Booking booking) {
                        System.out.println("Dummy Repo: Added booking: " + booking.toString());
                    }

                    @Override
                    public java.util.List<com.example.rinso.models.Booking> getActiveBookings() {
                        System.out.println("Dummy Repo: Getting active bookings");
                        return new java.util.ArrayList<>();
                    }
                };
            }
        }
        return bookingRepository;
    }

    public static CarRepository getCarRepository(Context context) {
        if (carRepository == null) {
            carRepository = CarRepository.getInstance(context);
        }
        return carRepository;
    }

    public static UserRepository getUserRepository(Context context) {
        if (userRepository == null) {
            userRepository = UserRepository.getInstance(context);
        }
        return userRepository;
    }

    public static void setBookingRepository(BookingRepository repository) {
        bookingRepository = repository;
    }
}
