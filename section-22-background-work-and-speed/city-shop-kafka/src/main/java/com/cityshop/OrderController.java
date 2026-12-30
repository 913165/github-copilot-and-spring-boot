package com.cityshop;

import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final KafkaTemplate<String, OrderPlaced> kafka;
    private final AtomicInteger numbers = new AtomicInteger();

    public OrderController(KafkaTemplate<String, OrderPlaced> kafka) {
        this.kafka = kafka;
    }

    @PostMapping
    public OrderPlaced place(@RequestBody NewOrder request) {
        OrderPlaced order = new OrderPlaced(numbers.incrementAndGet(),
                request.customer(), request.product());
        kafka.send("orders", order.customer(), order).join();
        return order;
    }
}
