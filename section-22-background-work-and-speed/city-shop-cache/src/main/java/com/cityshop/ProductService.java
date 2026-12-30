package com.cityshop;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final Map<Integer, Product> products =
            new ConcurrentHashMap<>(Map.of(
                    1, new Product(1, "Lamp", 900),
                    2, new Product(2, "Kettle", 1200),
                    3, new Product(3, "Chair", 2500)));

    @Cacheable(cacheNames = "products", key = "#id", sync = true)
    public Product find(int id) throws InterruptedException {
        Show.line("reading product " + id + " from the slow system");
        Thread.sleep(2_000);
        return products.get(id);
    }

    @CacheEvict(cacheNames = "products", key = "#id")
    public void changePrice(int id, int price) {
        products.computeIfPresent(id, (key, old) ->
                new Product(key, old.name(), price));
    }
}
