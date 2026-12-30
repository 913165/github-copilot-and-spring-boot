package com.converter;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.server.ResponseStatusException;

@Service
public class RateService {
    record Cached(OfficeRate rate, Instant at) {}
    record Result(OfficeRate rate, boolean fresh) {}

    static class NoRate extends RuntimeException {
        NoRate(String currency) {
            super("No rate for " + currency + " at the moment");
        }
    }

    private final RateClient client;
    private final Clock clock;
    private final ConcurrentHashMap<String, Cached> rates =
            new ConcurrentHashMap<>();

    RateService(RateClient client, Clock clock) {
        this.client = client;
        this.clock = clock;
    }

    Result rate(String currency) {
        Cached cached = rates.compute(currency, (key, old) -> {
            if (old != null && fresh(old)) {
                return old;
            }
            try {
                return new Cached(client.rate(key), clock.instant());
            } catch (RestClientResponseException e) {
                int status = e.getStatusCode().value();
                if (status == 404) {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }
                if (status != 503) {
                    throw e;
                }
                return fallback(key, old);
            } catch (ResourceAccessException e) {
                return fallback(key, old);
            }
        });
        return new Result(cached.rate(), fresh(cached));
    }

    private boolean fresh(Cached cached) {
        return clock.instant().isBefore(
                cached.at().plus(Duration.ofMinutes(10)));
    }

    private Cached fallback(String currency, Cached cached) {
        if (cached == null) {
            throw new NoRate(currency);
        }
        return cached;
    }
}
