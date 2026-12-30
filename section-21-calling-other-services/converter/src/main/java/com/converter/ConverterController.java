package com.converter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ConverterController {
    public record Conversion(BigDecimal rupees, BigDecimal amount,
            String currency, BigDecimal rate, LocalDate day,
            boolean fresh) {}

    private final RateService service;

    ConverterController(RateService service) {
        this.service = service;
    }

    @GetMapping("/convert")
    Conversion convert(@RequestParam("rupees") BigDecimal rupees,
                       @RequestParam("to") String currency) {
        if (rupees.signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        var result = service.rate(currency);
        var rate = result.rate();
        var amount = rupees.divide(rate.rupees(), 2, RoundingMode.HALF_EVEN);
        return new Conversion(rupees, amount, rate.currency(),
                rate.rupees(), rate.day(), result.fresh());
    }

    @ExceptionHandler(RateService.NoRate.class)
    ResponseEntity<String> noRate(RateService.NoRate e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .contentType(MediaType.TEXT_PLAIN)
                .body(e.getMessage());
    }
}
