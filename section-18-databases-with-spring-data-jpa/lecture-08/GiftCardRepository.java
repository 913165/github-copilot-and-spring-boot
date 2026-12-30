package com.cityshop;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GiftCardRepository
        extends JpaRepository<GiftCard, String> {
}
