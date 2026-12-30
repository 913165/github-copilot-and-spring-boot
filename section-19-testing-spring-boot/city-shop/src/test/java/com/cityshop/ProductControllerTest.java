package com.cityshop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired
    private MockMvcTester mvc;

    @MockitoBean
    private ProductRepository productRepository;

    @Test
    void returnsProductAsJson() {
        when(productRepository.findById(1))
                .thenReturn(Optional.of(new Product("Lamp", 500, 4)));

        assertThat(mvc.get().uri("/products/1").exchange())
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.name")
                .isEqualTo("Lamp");
    }

    @Test
    void unknownProductReturnsNotFound() {
        when(productRepository.findById(1)).thenReturn(Optional.empty());

        assertThat(mvc.get().uri("/products/1").exchange())
                .hasStatus(HttpStatus.NOT_FOUND);
    }

    @Test
    void createsProduct() {
        when(productRepository.save(any(Product.class)))
                .thenAnswer(call -> call.getArgument(0));

        assertThat(mvc.post().uri("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"name":"Lamp","price":500}
                        """)
                .exchange())
                .hasStatus(HttpStatus.CREATED)
                .bodyJson()
                .extractingPath("$.name")
                .isEqualTo("Lamp");

        verify(productRepository).save(any(Product.class));
    }
}
