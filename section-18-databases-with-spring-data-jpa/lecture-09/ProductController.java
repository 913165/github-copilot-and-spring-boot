package com.cityshop;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository products;

    public ProductController(ProductRepository products) {
        this.products = products;
    }

    @GetMapping
    public PageResponse all(
            @PageableDefault(size = 5, sort = "name") Pageable page) {
        return PageResponse.from(products.findAll(page));
    }
}
