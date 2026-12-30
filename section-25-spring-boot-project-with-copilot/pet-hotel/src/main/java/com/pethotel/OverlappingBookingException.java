package com.pethotel;

public class OverlappingBookingException extends RuntimeException {
    public OverlappingBookingException() {
        super("Room is already booked for these dates");
    }
}
