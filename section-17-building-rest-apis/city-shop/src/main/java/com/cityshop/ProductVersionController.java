package com.cityshop;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductVersionController {
    private final ProductStore store;

    public ProductVersionController(ProductStore store) {
        this.store = store;
    }

    @GetMapping(value = "/{id}", version = "1")
    public ProductResponse find1(@PathVariable("id") int id) {
        Product p = store.find(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductResponse.from(p);
    }

    @GetMapping(value = "/{id}", version = "2")
    public ProductResponse2 find2(@PathVariable("id") int id) {
        Product p = store.find(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductResponse2.from(p);
    }
}
