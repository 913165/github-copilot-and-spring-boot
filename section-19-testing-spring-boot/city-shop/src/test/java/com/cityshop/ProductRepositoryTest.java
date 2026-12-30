package com.cityshop;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductRepositoryTest {
    @Autowired
    private ProductRepository repository;

    @BeforeEach
    void setUp() {
        repository.saveAll(List.of(
                new Product("Desk Lamp", 1200),
                new Product("Floor Lamp", 3400),
                new Product("Mug", 250)
        ));
    }

    @Test
    void findsMatchingProductsWithinPrice() {
        var products = repository
                .findByNameContainingIgnoreCaseAndPriceLessThanEqualOrderByPriceAsc(
                        "lAmP", 3400);

        assertThat(products)
                .extracting(Product::getName)
                .containsExactly("Desk Lamp", "Floor Lamp");
    }

    @Test
    void findsTwoCheapestProducts() {
        var products = repository.findTop2ByOrderByPriceAsc();

        assertThat(products)
                .extracting(Product::getName)
                .containsExactly("Mug", "Desk Lamp");
    }
}
