package com.cityshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
public class PointsService {

    @TransactionalEventListener
    public void onOrderPlaced(OrderPlaced event) {
        Show.line(event.customer() + " gets "
                + event.price() / 100 + " points");
    }
}
