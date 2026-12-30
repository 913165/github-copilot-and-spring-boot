package com.cityshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OldController {
    @GetMapping("/old")
    public OldProduct old() {
        return new OldProduct();
    }
}
