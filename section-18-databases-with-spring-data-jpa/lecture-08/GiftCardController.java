package com.cityshop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GiftCardController {
    private final GiftCardRepository cards;
    private final GiftCardService service;

    public GiftCardController(GiftCardRepository cards,
            GiftCardService service) {
        this.cards = cards;
        this.service = service;
    }

    @GetMapping("/cards")
    public List<GiftCard> all() {
        return cards.findAll();
    }

    @PostMapping("/cards/move")
    public List<GiftCard> move(@RequestParam("from") String from,
            @RequestParam("to") String to,
            @RequestParam("amount") int amount) {
        service.move(from, to, amount);
        return cards.findAll();
    }
}
