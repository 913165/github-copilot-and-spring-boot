package com.cityshop;

import java.util.concurrent.atomic.AtomicBoolean;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailServer {

    private final AtomicBoolean online = new AtomicBoolean(true);

    public boolean isOnline() {
        return online.get();
    }

    @PutMapping("/mailserver/{state}")
    public void change(@PathVariable String state) {
        online.set(state.equals("on"));
    }
}
