package com.cityshop;

import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final StockService stockService;
    private final OrderMetrics metrics;
    private final AtomicInteger nextNumber = new AtomicInteger();

    public OrderService(StockService stockService, OrderMetrics metrics) {
        this.stockService = stockService;
        this.metrics = metrics;
    }

    public Order place(NewOrder order) {
        try {
            stockService.take(order.product(), order.pieces());
        } catch (OutOfStockException e) {
            metrics.refused();
            throw e;
        }
        metrics.placed(order.product());
        return new Order(nextNumber.incrementAndGet(),
                order.product(), order.pieces());
    }
}
