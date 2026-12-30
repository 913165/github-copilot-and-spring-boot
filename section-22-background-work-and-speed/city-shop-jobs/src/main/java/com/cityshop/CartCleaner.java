package com.cityshop;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CartCleaner {

    @Scheduled(fixedDelayString = "${shop.carts.pause}")
    public void clean() throws InterruptedException {
        Show.line("cleaning old carts ...");
        Thread.sleep(7_000);
        Show.line("old carts are gone");
    }
}
