package com.cityshop;

import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Component;

@Component
public class ProductStore {
    private final ConcurrentSkipListMap<Integer, Product> items =
            new ConcurrentSkipListMap<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public ProductStore() {
        add("Lamp", 1200, 700);
        add("Chair", 3400, 2100);
        add("Mug", 250, 90);
    }

    public Product add(String name, int price, int purchasePrice) {
        Product p = new Product(nextId.getAndIncrement(),
                name, price, purchasePrice);
        items.put(p.id(), p);
        return p;
    }

    public List<Product> all() {
        return List.copyOf(items.values());
    }

    public Optional<Product> find(int id) {
        return Optional.ofNullable(items.get(id));
    }

    public Product replace(int id, String name, int price,
            int purchasePrice) {
        return items.computeIfPresent(id,
                (key, old) -> new Product(key, name, price, purchasePrice));
    }
}
