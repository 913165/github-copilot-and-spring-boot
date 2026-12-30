package com.cityshop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    @GetMapping("/products")
    public List<Product> products() {
        return List.of(
                new Product("Lamp", 1200),
                new Product("Chair", 3400)
        );
    }
}
