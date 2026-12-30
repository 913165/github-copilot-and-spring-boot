package com.cityshop;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository products;

    public ProductController(ProductRepository products) {
        this.products = products;
    }

    @GetMapping
    public List<Product> all() {
        return products.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> one(@PathVariable("id") Integer id) {
        return ResponseEntity.of(products.findById(id));
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody NewProduct input) {
        Product product = new Product(input.name(), input.price());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(products.save(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        products.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    public record NewProduct(String name, int price) {
    }
}
