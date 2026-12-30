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
    public Product add(@RequestBody NewProduct p) {
        return store.add(p.name(), p.price());
    }

    @PutMapping("/{id}")
    public Product replace(@PathVariable("id") int id,
            @RequestBody NewProduct p) {
        return store.replace(id, p.name(), p.price());
    }

    @PatchMapping("/{id}/price")
    public Product price(@PathVariable("id") int id,
            @RequestBody NewPrice p) {
        return store.price(id, p.price());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") int id) {
        store.delete(id);
    }
}
