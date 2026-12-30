package com.cityshop;

import org.springframework.stereotype.Component;

@Component
public class DeliveryFee {
    public int fee(int total) {
        return total >= 2000 ? 0 : 80;
    }
}
