package com.cityshop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QueryController {
    private final ProductRepository products;

    public QueryController(ProductRepository products) {
        this.products = products;
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam("word") String word,
            @RequestParam("max") int max) {
        return products
                .findByNameContainingIgnoreCaseAndPriceLessThanEqualOrderByPriceAsc(
                        word, max);
    }

    @GetMapping("/products/cheapest")
    public List<Product> cheapest() {
        return products.findTop2ByOrderByPriceAsc();
    }

    @GetMapping("/products/between")
    public List<PriceTag> between(@RequestParam("from") int from,
            @RequestParam("to") int to) {
        return products.findPriceTags(from, to);
    }
}
