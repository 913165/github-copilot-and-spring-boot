package com.citylibrary.model;

public class Book extends LibraryItem implements Renewable {
    public Book(String title) {
        super(title);
    }

    @Override
    public int lateFee(int days) {
        return days * 5;
    }

    @Override
    public void renew() {
        System.out.println(getTitle() + " is renewed for 7 days.");
    }
}
