package com.cityshop;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("live")
public class SmsSender implements MessageSender {
    @Override
    public void send(String phone, String text) {
        System.out.println("SMS " + phone + " " + text);
    }
}
