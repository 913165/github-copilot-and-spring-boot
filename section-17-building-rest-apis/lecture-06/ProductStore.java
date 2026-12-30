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
        add("Lamp", 1200);
        add("Chair", 3400);
        add("Mug", 250);
    }

    public Product add(String name, int price) {
        Product p = new Product(nextId.getAndIncrement(), name, price);
        items.put(p.id(), p);
        return p;
    }

    public List<Product> all() {
        return List.copyOf(items.values());
    }

    public Optional<Product> find(int id) {
        return Optional.ofNullable(items.get(id));
    }

    public Product replace(int id, String name, int price) {
        return items.computeIfPresent(id,
                (key, old) -> new Product(key, name, price));
    }

    public Product price(int id, int price) {
        return items.computeIfPresent(id,
                (key, old) -> new Product(key, old.name(), price));
    }

    public boolean delete(int id) {
        return items.remove(id) != null;
    }
}
