package com.cityshop;

import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

@Service
public class DeliveryService {
    private final ParcelClient client;

    public DeliveryService(ParcelClient client) {
        this.client = client;
    }

    @Retryable(
            includes = {HttpServerErrorException.class,
                        ResourceAccessException.class},
            maxRetries = 3,
            delay = 500,
            multiplier = 2
    )
    public Rate rate(String pin) {
        return client.rate(pin);
    }

    @Retryable(
            includes = {HttpServerErrorException.class,
                        ResourceAccessException.class},
            maxRetries = 3,
            delay = 500,
            multiplier = 2
    )
    public Parcel book(NewParcel parcel, String key) {
        return client.book(parcel, key);
    }
}
