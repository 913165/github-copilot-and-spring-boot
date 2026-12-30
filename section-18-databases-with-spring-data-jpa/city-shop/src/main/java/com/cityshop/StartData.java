package com.cityshop;

import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartData implements ApplicationRunner {
    private final ProductRepository products;

    public StartData(ProductRepository products) {
        this.products = products;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (products.count() == 0) {
            products.saveAll(List.of(
                    new Product("Lamp", 1200),
                    new Product("Chair", 3400),
                    new Product("Mug", 250)));
        }
    }
}
