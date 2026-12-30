package com.cityshop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure
        .AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class ShopTest {
    @Autowired
    private RestTestClient client;

    @Test
    void createsAndFindsProduct() {
        client.post()
                .uri("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .body(new NewProduct("Kettle", 900))
                .exchange()
                .expectStatus().isCreated();

        client.get()
                .uri("/products")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[?(@.name == 'Kettle' && @.price == 900)]")
                .isNotEmpty();
    }
}
