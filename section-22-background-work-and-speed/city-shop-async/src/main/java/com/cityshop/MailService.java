package com.cityshop;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Async
    public void send(Order order) throws InterruptedException {
        Thread.sleep(3_000);
        if (order.customer().equals("Lucas")) {
            throw new IllegalStateException("no address for Lucas");
        }
        Show.line("mail sent to " + order.customer());
    }
}
