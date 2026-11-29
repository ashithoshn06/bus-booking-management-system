package com.example.busbooking.service;
public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(Integer id) { super("Booking with ID " + id + " was not found."); }
    public BookingNotFoundException(String message) { super(message); }
}
