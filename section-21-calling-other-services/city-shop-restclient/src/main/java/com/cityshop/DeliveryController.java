package com.cityshop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {
    private final ParcelService parcels;

    public DeliveryController(ParcelService parcels) {
        this.parcels = parcels;
    }

    @GetMapping("/{pin}")
    public Rate rate(@PathVariable("pin") String pin) {
        return parcels.rate(pin);
    }

    @GetMapping
    public List<Rate> rates() {
        return parcels.rates();
    }

    @GetMapping("/track/{number}")
    public Tracking track(@PathVariable("number") String number) {
        return parcels.track(number);
    }
}
