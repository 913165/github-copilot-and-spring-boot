package com.cityshop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class PriceList {

    private final Resource prices;

    public PriceList(@Value("classpath:prices.csv") Resource prices) {
        this.prices = prices;
    }

    public List<String> lines() {
        try (var reader = new BufferedReader(new InputStreamReader(
                prices.getInputStream(), StandardCharsets.UTF_8))) {
            return reader.lines().toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read prices.csv", e);
        }
    }
}
