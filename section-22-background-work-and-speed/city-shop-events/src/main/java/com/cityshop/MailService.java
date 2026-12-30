package com.cityshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
public class MailService {

    @TransactionalEventListener
    public void onOrderPlaced(OrderPlaced event) {
        Show.line("mail sent to " + event.customer()
                + " for order " + event.id());
    }
}
