package com.cityshop;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Optional;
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
    public List<ProductResponse> all() {
        return store.all().stream().map(ProductResponse::from).toList();
    }

    @PostMapping
    public ResponseEntity<ProductResponse> add(
            @Valid @RequestBody ProductRequest r) {
        Product p = store.add(r.name(), r.price(), r.purchasePrice());
        return ResponseEntity.created(URI.create("/products/" + p.id()))
                .body(ProductResponse.from(p));
    }

    @PutMapping("/{id}")
    public ProductResponse replace(@PathVariable("id") int id,
            @Valid @RequestBody ProductRequest r) {
        Product p = Optional.ofNullable(
                store.replace(id, r.name(), r.price(), r.purchasePrice()))
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductResponse.from(p);
    }
}
