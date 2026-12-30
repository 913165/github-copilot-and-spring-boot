package com.cityshop;

import java.time.Duration;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "shop")
public record ShopSettings(
        String name,
        String city,
        @DefaultValue("10") int maxItems,
        List<String> holidays,
        Duration pickupTime) {
}
