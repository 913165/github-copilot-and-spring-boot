package com.cityshop;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    @Async
    public void create(Order order) throws InterruptedException {
        Thread.sleep(2_000);
        Show.line("invoice created for order " + order.number());
    }
}
