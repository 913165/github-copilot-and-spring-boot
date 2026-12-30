package com.cityshop;

import java.time.LocalTime;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HoursController {
    private final LocalTime opens;
    private final LocalTime closes;

    public HoursController(
            @Value("${shop.opens}") String opens,
            @Value("${shop.closes}") String closes) {
        this.opens = LocalTime.parse(opens);
        this.closes = LocalTime.parse(closes);
    }

    @GetMapping("/status")
    public ShopStatus status() {
        return ShopHours.status(LocalTime.now(), opens, closes);
    }
}
