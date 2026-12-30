package com.cityshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
public class StockService {

    @TransactionalEventListener
    public void onOrderPlaced(OrderPlaced event) {
        Show.line("one " + event.product() + " less in stock");
    }
}
