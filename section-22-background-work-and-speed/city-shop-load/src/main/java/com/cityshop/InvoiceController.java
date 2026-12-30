package com.cityshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvoiceController {

    @GetMapping("/invoice")
    public String invoice() throws InterruptedException {
        Thread.sleep(1_000);
        return "ready";
    }
}
