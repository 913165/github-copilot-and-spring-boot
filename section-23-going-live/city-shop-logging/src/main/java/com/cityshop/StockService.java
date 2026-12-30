package com.cityshop;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class StockService {

    private final Map<String, Integer> stock = new ConcurrentHashMap<>(
            Map.of("Lamp", 8, "Chair", 40, "Kettle", 25));

    public int take(String product, int pieces) {
        if (product.equals("Sofa")) {
            throw new IllegalStateException("stock system does not answer");
        }
        return stock.merge(product, -pieces, (have, minus) -> {
            if (have + minus < 0) {
                throw new OutOfStockException(product);
            }
            return have + minus;
        });
    }
}
