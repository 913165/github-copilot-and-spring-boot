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
    private String email;
    private String product;

    protected ShopOrder() {
    }

    public ShopOrder(String customer, String email, String product) {
        this.customer = customer;
        this.email = email;
        this.product = product;
    }

    public Long getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getEmail() {
        return email;
    }

    public String getProduct() {
        return product;
    }
}
