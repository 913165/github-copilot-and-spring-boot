package com.cityshop;

import java.net.URI;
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
    public ResponseEntity<Product> add(@RequestBody NewProduct product) {
        Product p = store.add(product.name(), product.price());
        return ResponseEntity.created(URI.create("/products/" + p.id()))
                .body(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> replace(@PathVariable("id") int id,
            @RequestBody NewProduct product) {
        return ResponseEntity.ofNullable(
                store.replace(id, product.name(), product.price()));
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<Product> price(@PathVariable("id") int id,
            @RequestBody NewPrice price) {
        return ResponseEntity.ofNullable(store.price(id, price.price()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        if (store.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
