package com.pethotel;

public class PastCheckInException extends RuntimeException {
    public PastCheckInException() {
        super("Check-in cannot be in the past");
    }
}
