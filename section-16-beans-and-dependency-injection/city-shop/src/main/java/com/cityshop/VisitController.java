package com.cityshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VisitController {
    private final VisitCounter counter;

    public VisitController(VisitCounter counter) {
        this.counter = counter;
    }

    @GetMapping("/visits")
    public String visits() {
        return "You are visitor number " + counter.next();
    }
}
