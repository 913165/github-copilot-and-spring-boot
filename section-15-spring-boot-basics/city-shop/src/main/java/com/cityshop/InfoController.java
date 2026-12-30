package com.cityshop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {
    private final ShopInfo info;

    public InfoController(
            @Value("${shop.name}") String name,
            @Value("${shop.city}") String city,
            @Value("${shop.max-items:10}") int maxItems) {
        this.info = new ShopInfo(name, city, maxItems);
    }

    @GetMapping("/info")
    public ShopInfo info() {
        return info;
    }
}
