package com.pethotel;

public class InvalidStayException extends RuntimeException {
    public InvalidStayException() {
        super("Check-out must be after check-in");
    }
}
