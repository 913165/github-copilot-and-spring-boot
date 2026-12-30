package com.cityshop;

import java.io.IOException;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PriceController {

    private final PriceList priceList;

    public PriceController(PriceList priceList) {
        this.priceList = priceList;
    }

    @GetMapping("/prices")
    public List<String> prices() throws IOException {
        return priceList.lines();
    }
}
