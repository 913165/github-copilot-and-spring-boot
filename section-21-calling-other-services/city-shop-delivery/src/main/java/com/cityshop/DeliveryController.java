package com.cityshop;

import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeliveryController {
    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @GetMapping("/delivery/{pin}")
    public Rate rate(@PathVariable("pin") String pin) {
        return service.rate(pin);
    }

    @PostMapping("/delivery")
    public Parcel book(@RequestBody NewParcel parcel) {
        String key = UUID.randomUUID().toString();
        return service.book(parcel, key);
    }
}
