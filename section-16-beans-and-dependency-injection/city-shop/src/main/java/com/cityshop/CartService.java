package com.cityshop;

import org.springframework.stereotype.Service;

@Service
public class CartService {
    private final DeliveryFee deliveryFee;

    public CartService(DeliveryFee deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public int pay(int total) {
        return total + deliveryFee.fee(total);
    }
}
