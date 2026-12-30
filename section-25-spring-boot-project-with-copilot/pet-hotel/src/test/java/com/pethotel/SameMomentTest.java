package com.pethotel;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:samemoment;LOCK_TIMEOUT=30000",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.datasource.hikari.maximum-pool-size=20",
    "spring.flyway.enabled=true",
    "spring.jpa.hibernate.ddl-auto=validate"
})
@Import(SameMomentTest.TestClock.class)
class SameMomentTest {
    @Autowired
    private RoomRepository rooms;

    @Autowired
    private AppUserRepository users;

    @Autowired
    private BookingRepository bookings;

    @Autowired
    private BookingService service;

    @Test
    void onlyOneCustomerGetsTheRoom() throws Exception {
        Room room = rooms.saveAndFlush(new Room("Race room", Species.DOG, 100));
        List<Long> userIds = createUsers();
        NewBooking request = new NewBooking(
            room.getId(), Species.DOG, "Pet",
            LocalDate.of(2027, 1, 3), LocalDate.of(2027, 1, 5)
        );

        CountDownLatch ready = new CountDownLatch(20);
        CountDownLatch start = new CountDownLatch(1);
        ExecutorService executor = Executors.newFixedThreadPool(20);
        try {
            List<Future<Boolean>> results = new ArrayList<>();
            for (Long userId : userIds) {
                results.add(executor.submit(() -> {
                    ready.countDown();
                    start.await();
                    try {
                        service.book(userId, request);
                        return true;
                    } catch (OverlappingBookingException ex) {
                        return false;
                    }
                }));
            }

            boolean allReady = ready.await(15, TimeUnit.SECONDS);
            start.countDown();
            assertTrue(allReady, "Customers did not reach the start together");

            int successes = 0;
            for (Future<Boolean> result : results) {
                if (result.get(45, TimeUnit.SECONDS)) {
                    successes++;
                }
            }
            assertEquals(1, successes);

            long saved = bookings.findAll().stream()
                .filter(b -> b.getRoom().getId().equals(room.getId()))
                .filter(b -> b.getStatus() == BookingStatus.BOOKED)
                .count();
            assertEquals(1, saved);
        } finally {
            start.countDown();
            executor.shutdownNow();
        }
    }

    private List<Long> createUsers() {
        String prefix = UUID.randomUUID().toString();
        List<Long> ids = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            AppUser user = new AppUser(
                "Owner " + i, prefix + "-" + i + "@example.test",
                "123", "hash", Role.CUSTOMER
            );
            ids.add(users.saveAndFlush(user).getId());
        }
        return ids;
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
