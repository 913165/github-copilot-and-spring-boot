package com.cityhelmets;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.LocalDate;

@JsonPropertyOrder({"name", "size", "pricePerDay", "checkedOn"})
public class Helmet {

    private final String name;
    private final String size;
    private final int pricePerDay;
    private final LocalDate checkedOn;

    public Helmet(String name, String size, int pricePerDay,
            LocalDate checkedOn) {
        this.name = name;
        this.size = size;
        this.pricePerDay = pricePerDay;
        this.checkedOn = checkedOn;
    }

    public String getName() {
        return name;
    }

    public String getSize() {
        return size;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public LocalDate getCheckedOn() {
        return checkedOn;
    }
}
