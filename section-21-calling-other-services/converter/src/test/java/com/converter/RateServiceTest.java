package com.converter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.server.ResponseStatusException;

class RateServiceTest {
    private static final OfficeRate RATE = new OfficeRate(
            "EUR", new BigDecimal("104.35"), LocalDate.parse("2027-01-08"));

    private final RateClient client = mock(RateClient.class);
    private final MovingClock clock = new MovingClock();
    private RateService service;

    @BeforeEach
    void setUp() {
        service = new RateService(client, clock);
    }

    @Test
    void usesCacheForTenMinutes() {
        when(client.rate("EUR")).thenReturn(RATE);

        assertTrue(service.rate("EUR").fresh());
        clock.advance(Duration.ofMinutes(10).minusSeconds(1));
        assertEquals(RATE, service.rate("EUR").rate());

        verify(client, times(1)).rate("EUR");
    }

    @Test
    void refreshesAfterElevenMinutes() {
        when(client.rate("EUR")).thenReturn(RATE);

        service.rate("EUR");
        clock.advance(Duration.ofMinutes(11));
        assertTrue(service.rate("EUR").fresh());

        verify(client, times(2)).rate("EUR");
    }

    @Test
    void timeoutReturnsStaleRate() {
        when(client.rate("EUR")).thenReturn(RATE).thenThrow(timeout());

        service.rate("EUR");
        clock.advance(Duration.ofMinutes(11));
        var result = service.rate("EUR");

        assertEquals(RATE, result.rate());
        assertFalse(result.fresh());
    }

    @Test
    void timeoutWithoutRateThrowsNoRate() {
        when(client.rate("EUR")).thenThrow(timeout());

        var e = assertThrows(
                RateService.NoRate.class, () -> service.rate("EUR"));
        assertEquals("No rate for EUR at the moment", e.getMessage());
    }

    @Test
    void unknownCurrencyReturns404() {
        when(client.rate("XYZ")).thenThrow(
                HttpClientErrorException.create(
                        HttpStatus.NOT_FOUND, "Not Found", HttpHeaders.EMPTY,
                        new byte[0], StandardCharsets.UTF_8));

        var e = assertThrows(
                ResponseStatusException.class, () -> service.rate("XYZ"));
        assertEquals(HttpStatus.NOT_FOUND, e.getStatusCode());
    }

    private ResourceAccessException timeout() {
        return new ResourceAccessException(
                "timeout", new SocketTimeoutException());
    }

    private static class MovingClock extends Clock {
        private final AtomicReference<Instant> now;
        private final ZoneId zone;

        MovingClock() {
            this(new AtomicReference<>(Instant.parse("2027-01-08T00:00:00Z")),
                    ZoneOffset.UTC);
        }

        private MovingClock(AtomicReference<Instant> now, ZoneId zone) {
            this.now = now;
            this.zone = zone;
        }

        void advance(Duration duration) {
            now.updateAndGet(i -> i.plus(duration));
        }

        @Override
        public ZoneId getZone() {
            return zone;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return new MovingClock(now, zone);
        }

        @Override
        public Instant instant() {
            return now.get();
        }
    }
}
