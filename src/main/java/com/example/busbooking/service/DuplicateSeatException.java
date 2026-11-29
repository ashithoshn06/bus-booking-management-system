package com.example.busbooking.service;

public class DuplicateSeatException extends RuntimeException {
    public DuplicateSeatException(String message) { super(message); }
}
