package com.cityshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Welcome to City Shop";
    }

    @GetMapping("/team")
    public String team() {
        return "Priya and George work today.";
    }
}
