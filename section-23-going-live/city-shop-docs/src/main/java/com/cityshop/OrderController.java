package com.cityshop;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Operation(summary = "Place a new order.")
    @ApiResponse(responseCode = "201", description = "Order created",
            content = @Content(schema = @Schema(implementation = Order.class)))
    @ApiResponse(responseCode = "409", description = "Insufficient stock",
            content = @Content)
    @PostMapping
    public ResponseEntity<Order> place(@RequestBody NewOrder order) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.place(order));
    }

    @Operation(summary = "Find an order by number.")
    @ApiResponse(responseCode = "200", description = "Order found",
            content = @Content(schema = @Schema(implementation = Order.class)))
    @ApiResponse(responseCode = "404", description = "Order not found",
            content = @Content)
    @GetMapping("/{number}")
    public ResponseEntity<Order> find(@PathVariable int number) {
        return orderService.find(number)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
