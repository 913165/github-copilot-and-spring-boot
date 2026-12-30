package com.cityhelmets;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelmetController {

    private final HelmetService helmetService;
    private final PriceTag priceTag;

    public HelmetController(HelmetService helmetService, PriceTag priceTag) {
        this.helmetService = helmetService;
        this.priceTag = priceTag;
    }

    @GetMapping("/helmets")
    public List<Helmet> all() {
        return helmetService.all();
    }

    @GetMapping("/helmets/tags")
    public List<String> tags() {
        return helmetService.all().stream().map(priceTag::text).toList();
    }
}
