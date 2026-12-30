package com.cityshop;

import org.springframework.stereotype.Service;

@Service
public class StockService {

    public void reserve(Order order) throws InterruptedException {
        Thread.sleep(1_000);
        Show.line("stock reserved for " + order.product());
    }
}
