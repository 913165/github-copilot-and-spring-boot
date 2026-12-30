package com.citylibrary.model;

public class Magazine extends LibraryItem {
    public Magazine(String title) {
        super(title);
    }

    @Override
    public int lateFee(int days) {
        return days * 2;
    }
}
