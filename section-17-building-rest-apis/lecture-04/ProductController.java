package com.cityshop;

import java.util.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductStore store;

    public ProductController(ProductStore store) {
        this.store = store;
    }

    @GetMapping
    public List<Product> all() {
        return store.all();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> find(@PathVariable("id") int id) {
        return ResponseEntity.of(store.find(id));
    }

    @PostMapping
    public Product add(@RequestBody NewProduct product) {
        return store.add(product.name(), product.price());
    }
}
