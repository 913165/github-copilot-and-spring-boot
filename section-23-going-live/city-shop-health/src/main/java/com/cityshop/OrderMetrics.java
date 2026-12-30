package com.cityshop;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class OrderMetrics {

    private final MeterRegistry registry;

    public OrderMetrics(MeterRegistry registry) {
        this.registry = registry;
    }

    public void placed(String product) {
        registry.counter("shop.orders", "product", product).increment();
    }

    public void refused() {
        registry.counter("shop.orders.refused").increment();
    }
}
