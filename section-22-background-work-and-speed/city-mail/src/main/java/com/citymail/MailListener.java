package com.citymail;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MailListener {

    @KafkaListener(topics = "orders", groupId = "mail")
    public void onOrderPlaced(OrderPlaced order) {
        if (order.customer().equals("Lucas")) {
            Show.line("no address for Lucas");
            throw new IllegalStateException("no address for Lucas");
        }
        Show.line("mail to " + order.customer() + ": your "
                + order.product() + " is on the way");
    }
}
