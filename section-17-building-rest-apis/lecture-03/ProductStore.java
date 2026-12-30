package com.cityshop;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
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
        int id = nextId.getAndIncrement();
        Product product = new Product(id, name, price);
        items.put(id, product);
        return product;
    }

    public List<Product> all() {
        return List.copyOf(items.values());
    }

    public Optional<Product> find(int id) {
        return Optional.ofNullable(items.get(id));
    }

    public List<Product> search(String word, int max) {
        String text = word.toLowerCase(Locale.ROOT);
        return items.values().stream()
                .filter(p -> p.name().toLowerCase(Locale.ROOT)
                        .contains(text))
                .filter(p -> p.price() <= max).toList();
    }
}
