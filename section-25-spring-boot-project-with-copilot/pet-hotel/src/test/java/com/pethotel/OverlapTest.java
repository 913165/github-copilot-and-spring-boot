package com.pethotel;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = {
    "spring.flyway.enabled=true",
    "spring.jpa.hibernate.ddl-auto=validate"
})
@Import({BookingService.class, OverlapTest.TestClock.class})
class OverlapTest {
    @Autowired
    private RoomRepository rooms;

    @Autowired
    private AppUserRepository users;

    @Autowired
    private BookingRepository bookings;

    @Autowired
    private BookingService service;

    @Test
    void everyPairMatchesTheNightSet() {
        Room room = rooms.save(new Room("Test room", Species.DOG, 100));
        AppUser user = users.save(new AppUser(
            "Test owner", "overlap@example.test", "123", "hash", Role.CUSTOMER
        ));

        for (Stay first : stays()) {
            for (Stay second : stays()) {
                bookings.deleteAllInBatch();
                service.book(user.getId(), request(room.getId(), first));

                boolean rejected = false;
                try {
                    service.book(user.getId(), request(room.getId(), second));
                } catch (OverlappingBookingException ex) {
                    rejected = true;
                }

                boolean expected = !Collections.disjoint(
                    first.nights(), second.nights()
                );
                assertEquals(expected, rejected, first + " / " + second);
            }
        }
    }

    private List<Stay> stays() {
        LocalDate start = LocalDate.of(2027, 1, 1);
        List<Stay> result = new ArrayList<>();
        for (int arrival = 0; arrival < 6; arrival++) {
            for (int departure = arrival + 1; departure <= 6; departure++) {
                result.add(new Stay(
                    start.plusDays(arrival), start.plusDays(departure)
                ));
            }
        }
        return result;
    }

    private NewBooking request(Long roomId, Stay stay) {
        return new NewBooking(
            roomId, Species.DOG, "Pet", stay.checkIn(), stay.checkOut()
        );
    }

    private record Stay(LocalDate checkIn, LocalDate checkOut) {
        Set<LocalDate> nights() {
            return checkIn.datesUntil(checkOut).collect(Collectors.toSet());
        }
    }

    @TestConfiguration
    static class TestClock {
        @Bean
        @Primary
        Clock fixedClock() {
            return Clock.fixed(
                Instant.parse("2027-01-01T00:00:00Z"), ZoneOffset.UTC
            );
        }
    }
}
