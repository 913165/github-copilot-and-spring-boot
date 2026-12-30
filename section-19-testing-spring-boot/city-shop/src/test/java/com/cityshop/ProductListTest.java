package com.cityshop;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductListTest {
    @Autowired
    private ProductRepository repository;

    @Test
    void sortsNamesWithoutCaseSensitivity() {
        repository.saveAll(List.of(
                new Product("Vase", 100),
                new Product("kettle", 200)
        ));

        var products = repository.findAllByOrderByNameAsc();

        assertThat(products)
                .extracting(Product::getName)
                .containsExactly("kettle", "Vase");
    }
}
