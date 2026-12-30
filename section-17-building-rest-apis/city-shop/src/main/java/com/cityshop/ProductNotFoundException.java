package com.cityshop;

public class ProductNotFoundException extends RuntimeException {
    private final int id;

    public ProductNotFoundException(int id) {
        super("Product " + id + " was not found.");
        this.id = id;
    }

    public int id() {
        return id;
    }
}
