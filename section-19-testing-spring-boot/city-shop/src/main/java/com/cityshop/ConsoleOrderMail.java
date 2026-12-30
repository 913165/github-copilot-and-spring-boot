package com.cityshop;

import org.springframework.stereotype.Component;

@Component
public class ConsoleOrderMail implements OrderMail {
    @Override
    public void send(String to, String text) {
        System.out.println("Mail to " + to + ": " + text);
    }
}
