package com.cityshop;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final JdbcClient jdbcClient;

    public OrderController(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(
            @PathVariable long id,
            Authentication authentication) {
        return jdbcClient.sql("""
                SELECT id, customer, product, price, address
                FROM customer_order
                WHERE id = :id AND customer = :customer
                """)
                .param("id", id)
                .param("customer", authentication.getName())
                .query(Order.class)
                .optional()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Order> searchOrders(
            @RequestParam String word,
            Authentication authentication) {
        return jdbcClient.sql("""
                SELECT id, customer, product, price, address
                FROM customer_order
                WHERE customer = :customer AND product LIKE :word
                """)
                .param("customer", authentication.getName())
                .param("word", "%" + word + "%")
                .query(Order.class)
                .list();
    }

    @PutMapping(path = "/{id}/address", consumes = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<Void> updateAddress(
            @PathVariable long id,
            @RequestBody String address,
            Authentication authentication) {
        int updated = jdbcClient.sql("""
                UPDATE customer_order
                SET address = :address
                WHERE id = :id AND customer = :customer
                """)
                .param("address", address)
                .param("id", id)
                .param("customer", authentication.getName())
                .update();

        return updated == 0
                ? ResponseEntity.notFound().build()
                : ResponseEntity.noContent().build();
    }

    public record Order(
            long id,
            String customer,
            String product,
            BigDecimal price,
            String address) {
    }
}
