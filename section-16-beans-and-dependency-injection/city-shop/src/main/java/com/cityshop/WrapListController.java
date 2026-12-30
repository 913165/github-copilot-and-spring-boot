package com.cityshop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WrapListController {
    private final List<Wrapping> wrappings;

    public WrapListController(List<Wrapping> wrappings) {
        this.wrappings = wrappings;
    }

    @GetMapping("/wraps")
    public List<String> wraps() {
        return wrappings.stream().map(w -> w.wrap("Chair")).toList();
    }
}
