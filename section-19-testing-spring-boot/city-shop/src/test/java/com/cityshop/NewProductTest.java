package com.cityshop;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@WebMvcTest(ProductController.class)
class NewProductTest {
    @Autowired
    private MockMvcTester mvc;

    @MockitoBean
    private ProductRepository productRepository;

    @ParameterizedTest
    @CsvSource({
            "'', 100",
            "' ', 100",
            "'Lamp', 0",
            "'Lamp', -1"
    })
    void rejectsInvalidProduct(String name, int price) {
        String json = """
                {"name":"%s","price":%d}
                """.formatted(name, price);

        assertThat(mvc.post().uri("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json)
                .exchange())
                .hasStatus(HttpStatus.BAD_REQUEST);

        verify(productRepository, never()).save(any(Product.class));
    }
}
