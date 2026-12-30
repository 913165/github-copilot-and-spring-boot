package com.cityshop;

import java.util.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductStore store;

    public ProductController(ProductStore store) {
        this.store = store;
    }

    @GetMapping
    public List<Product> all() {
        return store.all();
    }

    @GetMapping("/cheapest")
    public ResponseEntity<Product> cheapest() {
        return ResponseEntity.of(store.all().stream()
                .min(Comparator.comparingInt(Product::price)));
    }

    @GetMapping("/prices")
    public Map<String, Integer> prices() {
        Map<String, Integer> prices = new LinkedHashMap<>();
        store.all().forEach(p -> prices.put(p.name(), p.price()));
        return prices;
    }
}
