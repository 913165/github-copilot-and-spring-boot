package com.cityhelmets;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"name", "street", "city"})
public class ShopInfo {

    private String name = "City Helmets";
    private String street = "Park Road 5";
    private String city = "Pune";

    public String getName() {
        return name;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }
}
