package com.cityevents;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    private final Map<Integer, Event> events = Map.of(
            1, new Event(1, "Cooking Evening", 30),
            2, new Event(2, "Night Walk", 12));
    private final Map<Integer, Booking> bookings = new HashMap<>();
    private int nextId = 1;

    public synchronized List<EventResponse> events() {
        return events.values().stream()
                .map(e -> new EventResponse(
                        e.id(), e.title(), e.places(), free(e)))
                .toList();
    }

    public synchronized EventResponse event(int id) {
        Event e = getEvent(id);
        return new EventResponse(e.id(), e.title(), e.places(), free(e));
    }

    public synchronized Booking book(int eventId, BookingRequest request) {
        Event e = getEvent(eventId);
        int free = free(e);
        if (request.places() > free)
            throw new BookingException(HttpStatus.CONFLICT,
                    "Only " + free + " places are free.");
        Booking b = new Booking(nextId++, eventId, request.name(),
                request.places());
        bookings.put(b.id(), b);
        return b;
    }

    public synchronized Booking find(int id) {
        return Optional.ofNullable(bookings.get(id)).orElseThrow(() ->
                new BookingException(HttpStatus.NOT_FOUND, "Booking not found."));
    }

    public synchronized void cancel(int id) {
        find(id);
        bookings.remove(id);
    }

    private Event getEvent(int id) {
        return Optional.ofNullable(events.get(id)).orElseThrow(() ->
                new BookingException(HttpStatus.NOT_FOUND, "Event not found."));
    }

    private int free(Event e) {
        return e.places() - bookings.values().stream()
                .filter(b -> b.eventId() == e.id())
                .mapToInt(Booking::places).sum();
    }
}
