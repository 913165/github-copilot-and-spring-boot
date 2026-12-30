package com.cityshop;

import java.util.concurrent.atomic.AtomicBoolean;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeMailServer implements MailSender {

    private final AtomicBoolean on = new AtomicBoolean(true);

    @PutMapping("/mailserver/{state}")
    public void change(@PathVariable String state) {
        on.set(state.equals("on"));
        Show.line("mail server is " + state);
    }

    @Override
    public void send(String email, String text) {
        if (!on.get()) {
            throw new IllegalStateException("mail server is away");
        }
        if (!email.contains("@")) {
            throw new IllegalStateException("wrong address " + email);
        }
    }
}
