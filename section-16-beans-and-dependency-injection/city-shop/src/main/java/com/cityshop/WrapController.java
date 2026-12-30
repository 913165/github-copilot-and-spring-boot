package com.cityshop;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WrapController {
    private final Wrapping standard;
    private final Wrapping box;

    public WrapController(
            Wrapping standard, @Qualifier("boxWrap") Wrapping box) {
        this.standard = standard;
        this.box = box;
    }

    @GetMapping("/wrap")
    public String wrap() {
        return standard.wrap("Lamp");
    }

    @GetMapping("/wrap/box")
    public String box() {
        return box.wrap("Lamp");
    }
}
