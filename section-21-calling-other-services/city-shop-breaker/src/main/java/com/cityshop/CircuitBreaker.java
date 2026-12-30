package com.cityshop;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.function.Supplier;
import org.springframework.web.client.HttpClientErrorException;

public class CircuitBreaker {
    private final int maxFailures;
    private final Duration pause;
    private final Clock clock;
    private State state = State.CLOSED;
    private int failures;
    private Instant openUntil;

    public CircuitBreaker(int maxFailures, Duration pause, Clock clock) {
        this.maxFailures = maxFailures;
        this.pause = pause;
        this.clock = clock;
    }

    public <T> T call(Supplier<T> action, Supplier<T> fallback) {
        if (!allowed()) return fallback.get();
        T result;
        try {
            result = action.get();
        } catch (HttpClientErrorException e) {
            success();
            throw e;
        } catch (RuntimeException e) {
            failure();
            return fallback.get();
        }
        success();
        return result;
    }

    private synchronized boolean allowed() {
        if (state == State.HALF_OPEN) return false;
        if (state == State.OPEN) {
            if (clock.instant().isBefore(openUntil)) return false;
            change(State.HALF_OPEN);
        }
        return true;
    }

    private synchronized void success() {
        if (state == State.OPEN) return;
        failures = 0;
        if (state == State.HALF_OPEN) change(State.CLOSED);
    }

    private synchronized void failure() {
        if (state == State.OPEN) return;
        if (state == State.HALF_OPEN || ++failures >= maxFailures) {
            openUntil = clock.instant().plus(pause);
            change(State.OPEN);
        }
    }

    private void change(State next) {
        System.out.println(state + " -> " + next);
        state = next;
    }
}
