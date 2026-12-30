package com.cityshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/{id}")
    public Product find(@PathVariable int id) throws InterruptedException {
        return productService.find(id);
    }

    @PutMapping("/products/{id}/price/{price}")
    public void changePrice(@PathVariable int id, @PathVariable int price) {
        productService.changePrice(id, price);
    }
}
