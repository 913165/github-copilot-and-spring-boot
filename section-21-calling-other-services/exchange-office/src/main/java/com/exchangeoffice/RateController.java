package com.exchangeoffice;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class RateController {
    enum Mood { GOOD, SLOW, BROKEN }

    public record Rate(String currency, BigDecimal rupees, LocalDate day) {}

    private final Map<String, BigDecimal> rates = Map.of(
            "EUR", new BigDecimal("104.35"),
            "USD", new BigDecimal("89.72"),
            "GBP", new BigDecimal("121.08")
    );
    private volatile Mood mood = Mood.GOOD;

    @PutMapping("/mood/{mood}")
    void mood(@PathVariable("mood") Mood mood) {
        this.mood = mood;
    }

    @GetMapping("/rates/{currency}")
    Rate rate(@PathVariable("currency") String currency)
            throws InterruptedException {
        Mood current = mood;
        if (current == Mood.SLOW) {
            Thread.sleep(Duration.ofSeconds(10));
        }
        if (current == Mood.BROKEN) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE);
        }
        BigDecimal value = rates.get(currency);
        if (value == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return new Rate(currency, value, LocalDate.parse("2027-01-08"));
    }
}
