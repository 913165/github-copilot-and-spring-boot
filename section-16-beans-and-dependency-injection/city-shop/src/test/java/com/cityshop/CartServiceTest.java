package com.cityshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CartServiceTest {
    private final CartService cart = new CartService(new DeliveryFee());

    @Test
    public void addsDeliveryFee() {
        assertEquals(1280, cart.pay(1200));
    }

    @Test
    public void givesFreeDelivery() {
        assertEquals(2000, cart.pay(2000));
    }
}
