package com.citybikes;

import java.time.LocalDateTime;

public record RentalView(Long id, String bike, String customer,
        LocalDateTime startedAt, LocalDateTime endedAt, int price) {

    static RentalView of(Rental rental) {
        return new RentalView(rental.getId(), rental.getBike().getName(),
                rental.getCustomer(), rental.getStartedAt(),
                rental.getEndedAt(), rental.getPrice());
    }
}
