package com.citybikes;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RentalService {

    private final BikeRepository bikes;
    private final RentalRepository rentals;
    private final Clock clock;

    public RentalService(BikeRepository bikes, RentalRepository rentals,
            Clock clock) {
        this.bikes = bikes;
        this.rentals = rentals;
        this.clock = clock;
    }

    @Transactional
    public RentalView start(NewRental order) {
        Bike bike = bikes.findById(order.bikeId())
                .orElseThrow(() -> new NotFoundException(
                        "Bike", order.bikeId()));
        bike.take();
        Rental rental = new Rental(bike, order.customer(),
                LocalDateTime.now(clock));
        return RentalView.of(rentals.save(rental));
    }

    @Transactional
    public RentalView end(Long id) {
        Rental rental = rentals.findByIdForUpdate(id)
                .orElseThrow(() -> new NotFoundException("Rental", id));

        if (rental.getEndedAt() != null) {
            throw new RentalAlreadyEndedException(id);
        }

        LocalDateTime endedAt = LocalDateTime.now(clock);
        Duration elapsed = Duration.between(rental.getStartedAt(), endedAt);
        if (elapsed.isNegative()) {
            throw new IllegalStateException(
                    "Rental end time precedes its start time");
        }

        long hours = elapsed.getSeconds() / 3600;
        if (elapsed.getSeconds() % 3600 != 0 || elapsed.getNano() != 0) {
            hours++;
        }

        int price = Math.toIntExact(Math.multiplyExact(
                hours, (long) rental.getBike().getPricePerHour()));
        rental.finish(endedAt, price);
        return RentalView.of(rental);
    }

    @Transactional
    public RentalView discount(Long id, int percent) {
        Rental rental = rentals.findById(id)
                .orElseThrow(() -> new NotFoundException("Rental", id));
        rental.applyDiscount(percent);
        return RentalView.of(rental);
    }
}
