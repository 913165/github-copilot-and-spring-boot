package com.cityshop;

import java.util.concurrent.CompletableFuture;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductPageController {

    private final ProductFacts facts;

    public ProductPageController(ProductFacts facts) {
        this.facts = facts;
    }

    @GetMapping("/page/{id}")
    public CompletableFuture<ProductPage> page(@PathVariable int id)
            throws InterruptedException {
        CompletableFuture<Integer> price = facts.price(id);
        CompletableFuture<Integer> stock = facts.stock(id);
        CompletableFuture<Double> stars = facts.stars(id);
        return CompletableFuture.allOf(price, stock, stars)
                .thenApply(done -> new ProductPage(
                        price.join(), stock.join(), stars.join()));
    }
}
