package com.pethotel;

public class SpeciesMismatchException extends RuntimeException {
    public SpeciesMismatchException() {
        super("Species does not match the room");
    }
}
