package com.citybikes;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RentalServiceTest {

    private final BikeRepository bikes = mock(BikeRepository.class);
    private final RentalRepository rentals = mock(RentalRepository.class);
    private final Bike bike = mock(Bike.class);
    private final Rental rental = mock(Rental.class);
    private final Clock clock = Clock.fixed(
            Instant.parse("2026-01-01T12:00:00Z"), ZoneOffset.UTC);
    private final RentalService service = new RentalService(bikes, rentals, clock);
    private final LocalDateTime endedAt = LocalDateTime.now(clock);

    @BeforeEach
    void setUp() {
        when(rentals.findByIdForUpdate(1L)).thenReturn(Optional.of(rental));
        when(rental.getBike()).thenReturn(bike);
        when(bike.getPricePerHour()).thenReturn(100);
    }

    @Test
    void twoHoursAndOneMinuteCostThreeHours() {
        when(rental.getStartedAt()).thenReturn(endedAt.minusHours(2).minusMinutes(1));

        service.end(1L);

        verify(rental).finish(endedAt, 300);
    }

    @Test
    void exactlyTwoHoursCostTwoHours() {
        when(rental.getStartedAt()).thenReturn(endedAt.minusHours(2));

        service.end(1L);

        verify(rental).finish(endedAt, 200);
    }

    @Test
    void endingTwoTimesThrowsAnException() {
        when(rental.getStartedAt()).thenReturn(endedAt.minusHours(2));
        when(rental.getEndedAt()).thenReturn(null, endedAt);

        service.end(1L);

        assertThrows(RentalAlreadyEndedException.class, () -> service.end(1L));
        verify(rental, times(1)).finish(endedAt, 200);
    }
}
