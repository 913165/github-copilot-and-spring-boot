package com.cityshop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:test")
class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Test
    @DisplayName("every order gets the next number")
    void nextNumber() {
        Order first = orderService.place(order("Lamp", 1));
        Order second = orderService.place(order("Chair", 2));
        assertThat(second.number()).isEqualTo(first.number() + 1);
    }

    @Test
    @DisplayName("an order keeps its pieces")
    void keepsThePieces() {
        Order placed = orderService.place(order("Lamp", 5));
        assertThat(placed.pieces()).isEqualTo(5);
    }

    private NewOrder order(String product, int pieces) {
        return new NewOrder("Olivia", "olivia@example.com", product, pieces);
    }
}
