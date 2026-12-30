package com.cityshop;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!live")
public class ScreenSender implements MessageSender {
    @Override
    public void send(String phone, String text) {
        System.out.println("SCREEN " + phone + " " + text);
    }
}
