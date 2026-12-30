package com.cityshop;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderWatcher {

    @Scheduled(fixedRateString = "${shop.orders.every}")
    public void watch() {
        Show.line("looking for new orders");
    }
}
