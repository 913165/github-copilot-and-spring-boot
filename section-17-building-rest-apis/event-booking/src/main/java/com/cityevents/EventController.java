package com.cityevents;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EventController {
    private final BookingService service;

    public EventController(BookingService service) {
        this.service = service;
    }

    @GetMapping("/events")
    public List<EventResponse> events() {
        return service.events();
    }

    @GetMapping("/events/{id}")
    public EventResponse event(@PathVariable("id") int id) {
        return service.event(id);
    }

    @PostMapping("/events/{id}/bookings")
    public ResponseEntity<Booking> book(@PathVariable("id") int id,
            @Valid @RequestBody BookingRequest request) {
        Booking booking = service.book(id, request);
        return ResponseEntity.created(
                URI.create("/bookings/" + booking.id())).body(booking);
    }

    @GetMapping("/bookings/{id}")
    public Booking find(@PathVariable("id") int id) {
        return service.find(id);
    }

    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<Void> cancel(@PathVariable("id") int id) {
        service.cancel(id);
        return ResponseEntity.noContent().build();
    }
}
