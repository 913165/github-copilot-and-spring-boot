package com.cityevents;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

public class BookingServiceTest {
    @Test
    public void booksThirtyPlaces() {
        BookingService service = new BookingService();
        AtomicInteger good = new AtomicInteger();
        AtomicInteger rejected = new AtomicInteger();
        try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100; i++) {
                pool.execute(() -> {
                    try {
                        service.book(1, new BookingRequest("Visitor", 1));
                        good.incrementAndGet();
                    } catch (BookingException e) {
                        if (e.status() == HttpStatus.CONFLICT)
                            rejected.incrementAndGet();
                    }
                });
            }
        }
        assertEquals(30, good.get());
        assertEquals(70, rejected.get());
        assertEquals(0, service.event(1).free());
    }
}
