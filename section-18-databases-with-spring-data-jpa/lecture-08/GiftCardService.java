package com.cityshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GiftCardService {
    private final GiftCardRepository cards;

    public GiftCardService(GiftCardRepository cards) {
        this.cards = cards;
    }

    @Transactional
    public void move(String fromId, String toId, int amount) {
        GiftCard from = cards.findById(fromId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown card: " + fromId));
        from.take(amount);
        cards.save(from);

        GiftCard to = cards.findById(toId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown card: " + toId));
        to.add(amount);
        cards.save(to);
    }
}
