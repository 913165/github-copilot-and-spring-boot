package com.citybikes;

public class BikeNotFreeException extends RuntimeException {

    public BikeNotFreeException(String bike) {
        super(bike + " is not free");
    }
}
