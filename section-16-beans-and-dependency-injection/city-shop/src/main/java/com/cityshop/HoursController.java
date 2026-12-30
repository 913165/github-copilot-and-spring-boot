package com.cityshop;

import java.time.Clock;
import java.time.LocalTime;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HoursController {
    private final Clock clock;
    private final LocalTime opens;
    private final LocalTime closes;

    public HoursController(
            Clock clock,
            @Value("${shop.opens}") LocalTime opens,
            @Value("${shop.closes}") LocalTime closes) {
        this.clock = clock;
        this.opens = opens;
        this.closes = closes;
    }

    @GetMapping("/status")
    public ShopStatus status() {
        return ShopHours.status(LocalTime.now(clock), opens, closes);
    }
}
