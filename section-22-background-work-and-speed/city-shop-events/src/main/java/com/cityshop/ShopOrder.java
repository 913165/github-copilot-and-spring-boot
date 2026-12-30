package com.cityshop;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ShopOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customer;
    private String product;
    private int price;

    protected ShopOrder() {
    }

    public ShopOrder(String customer, String product, int price) {
        this.customer = customer;
        this.product = product;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getProduct() {
        return product;
    }

    public int getPrice() {
        return price;
    }
}
