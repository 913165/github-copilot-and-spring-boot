package com.cityshop;

import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartData implements ApplicationRunner {
    private final GiftCardRepository cards;

    public StartData(GiftCardRepository cards) {
        this.cards = cards;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (cards.count() == 0) {
            cards.saveAll(List.of(
                    new GiftCard("A100", "Howard", 1000),
                    new GiftCard("B200", "Molly", 1000)));
        }
    }
}
