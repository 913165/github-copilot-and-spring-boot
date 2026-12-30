package com.cityshop;

import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private static final Logger log =
            LoggerFactory.getLogger(OrderService.class);

    private final StockService stockService;
    private final AtomicInteger nextNumber = new AtomicInteger();

    public OrderService(StockService stockService) {
        this.stockService = stockService;
    }

    public Order place(NewOrder order) {
        int remaining;
        try {
            remaining = stockService.take(order.product(), order.pieces());
        } catch (OutOfStockException e) {
            log.warn("Order refused, not enough: {} x {}",
                    order.pieces(), order.product());
            throw e;
        } catch (IllegalStateException e) {
            log.error("Stock system failed", e);
            throw e;
        }
        Order placed = new Order(nextNumber.incrementAndGet(),
                order.product(), order.pieces());
        log.info("New order placed: {}, {} x {}", placed.number(),
                placed.pieces(), placed.product());
        if (remaining <= 3) {
            log.warn("Low stock for product {}: {} pieces remaining",
                    order.product(), remaining);
        }
        return placed;
    }
}
