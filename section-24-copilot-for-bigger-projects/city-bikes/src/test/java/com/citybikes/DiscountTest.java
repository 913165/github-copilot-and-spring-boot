package com.citybikes;

import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
@Transactional
class DiscountTest {
    @Autowired BikeRepository bikes;
    @Autowired RentalRepository rentals;
    @Autowired RentalController controller;
    @Autowired EntityManager entityManager;

    @Test
    void discountingAnOldRentalDoesNotFreeTheBike() {
        Bike bike = bikes.saveAndFlush(new Bike("City Bike", 50));
        LocalDateTime start = LocalDateTime.of(2026, 12, 30, 9, 0);

        Rental emma = new Rental(bike, "Emma", start);
        if (bike.isFree()) {
            bike.take();
        }
        emma.finish(start.plusHours(1), 100);
        emma = rentals.saveAndFlush(emma);

        Rental jack = new Rental(bike, "Jack", start.plusHours(2));
        if (bike.isFree()) {
            bike.take();
        }
        rentals.saveAndFlush(jack);

        assertFalse(bike.isFree());

        controller.discount(emma.getId(), 10);
        entityManager.flush();
        entityManager.refresh(bike);

        assertFalse(bike.isFree());
    }
}
