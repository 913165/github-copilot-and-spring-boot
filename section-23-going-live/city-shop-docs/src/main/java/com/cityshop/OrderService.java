package com.cityshop;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final StockService stockService;
    private final Map<Integer, Order> orders = new ConcurrentHashMap<>();
    private final AtomicInteger nextNumber = new AtomicInteger();

    public OrderService(StockService stockService) {
        this.stockService = stockService;
    }

    public Order place(NewOrder order) {
        stockService.take(order.product(), order.pieces());
        Order placed = new Order(nextNumber.incrementAndGet(),
                order.product(), order.pieces());
        orders.put(placed.number(), placed);
        return placed;
    }

    public Optional<Order> find(int number) {
        return Optional.ofNullable(orders.get(number));
    }
}
