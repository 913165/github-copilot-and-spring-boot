package com.cityshop;

public class DeliveryFee {
    public int of(int price, boolean express) {
        int fee = price >= 2000 ? 0 : 80;
        return express ? fee + 150 : fee;
    }
}
