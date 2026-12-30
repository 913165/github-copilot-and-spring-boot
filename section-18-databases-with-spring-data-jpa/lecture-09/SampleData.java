package com.cityshop;

import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class SampleData implements ApplicationRunner {
    private final ProductRepository products;

    public SampleData(ProductRepository products) {
        this.products = products;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (products.count() == 0) {
            String[] colors = {"Red", "Blue", "Green", "White"};
            String[] things = {
                    "Lamp", "Chair", "Mug", "Table", "Clock", "Vase"
            };
            int[] prices = {1200, 3400, 250, 6500, 1800, 2200};
            List<Product> items = new ArrayList<>();
            for (int color = 0; color < colors.length; color++) {
                for (int thing = 0; thing < things.length; thing++) {
                    String name = colors[color] + " " + things[thing];
                    int price = prices[thing] + color * 50;
                    items.add(new Product(name, price));
                }
            }
            products.saveAll(items);
        }
    }
}
