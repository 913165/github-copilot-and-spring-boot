package com.cityshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {
    private final CartService cart;

    public CartController(CartService cart) {
        this.cart = cart;
    }

    @GetMapping("/cart")
    public String cart() {
        return "You pay " + cart.pay(1200)
                + " rupees for a total of 1200";
    }
}
