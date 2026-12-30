package com.cityshop;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orders;
    private final ApplicationEventPublisher events;

    public OrderService(OrderRepository orders,
            ApplicationEventPublisher events) {
        this.orders = orders;
        this.events = events;
    }

    @Transactional
    public ShopOrder place(NewOrder request) {
        ShopOrder order = orders.save(new ShopOrder(request.customer(),
                request.product(), request.price()));
        events.publishEvent(new OrderPlaced(order.getId(),
                order.getCustomer(), order.getProduct(), order.getPrice()));
        if (request.price() > 5000) {
            throw new IllegalStateException("too expensive, ask the boss first");
        }
        return order;
    }
}
