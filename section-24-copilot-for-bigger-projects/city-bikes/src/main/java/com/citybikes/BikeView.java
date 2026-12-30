package com.citybikes;

public record BikeView(Long id, String name, int pricePerHour) {

    public static BikeView of(Bike bike) {
        return new BikeView(bike.getId(), bike.getName(), bike.getPricePerHour());
    }
}
