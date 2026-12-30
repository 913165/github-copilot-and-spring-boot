package com.cityhelmets;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PriceTagTest {

    @Autowired
    private PriceTag priceTag;

    @Test
    void theTagLooksLikeBefore() {
        Helmet road = new Helmet("Road", "M", 30, LocalDate.of(2026, 11, 3));
        assertEquals("""
                {"name":"Road","size":"M","pricePerDay":30,\
                "checkedOn":"2026-11-03"}""", priceTag.text(road));
    }
}
