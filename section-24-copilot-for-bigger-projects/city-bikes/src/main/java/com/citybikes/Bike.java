package com.citybikes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int pricePerHour;
    private boolean free = true;

    protected Bike() {
    }

    public Bike(String name, int pricePerHour) {
        this.name = name;
        this.pricePerHour = pricePerHour;
    }

    public void take() {
        if (!free) {
            throw new BikeNotFreeException(name);
        }
        free = false;
    }

    public void bringBack() {
        free = true;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPricePerHour() {
        return pricePerHour;
    }

    public boolean isFree() {
        return free;
    }
}
