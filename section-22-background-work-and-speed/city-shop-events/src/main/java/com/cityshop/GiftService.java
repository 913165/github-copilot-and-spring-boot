package com.cityshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
public class GiftService {

    @TransactionalEventListener(condition = "#event.price >= 2000")
    public void onOrderPlaced(OrderPlaced event) {
        Show.line("a small gift for " + event.customer());
    }
}
