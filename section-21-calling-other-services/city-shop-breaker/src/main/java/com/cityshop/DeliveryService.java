package com.cityshop;

import java.time.Clock;
import java.time.Duration;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {
    private final ParcelClient client;
    private final CircuitBreaker breaker =
            new CircuitBreaker(3, Duration.ofSeconds(10), Clock.systemUTC());

    public DeliveryService(ParcelClient client) {
        this.client = client;
    }

    public Rate rate(String pin) {
        return breaker.call(
                () -> client.rate(pin),
                () -> new Rate(pin, 7, 100)
        );
    }
}
