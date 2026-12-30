package com.citybikes;

public class RentalAlreadyEndedException extends RuntimeException {

    public RentalAlreadyEndedException(Long id) {
        super("Rental " + id + " has already ended");
    }
}
