package com.citybikes;

public class PriceCalculator {

    public int price(int pricePerHour, int minutes) {
        return pricePerHour * Math.min((minutes - 1) / 60 + 1, 5);
    }
}
