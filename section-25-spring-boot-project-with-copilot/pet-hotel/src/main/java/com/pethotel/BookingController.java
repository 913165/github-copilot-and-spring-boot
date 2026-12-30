package com.pethotel;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookings;

    public BookingController(BookingService bookings) {
        this.bookings = bookings;
    }

    @PostMapping
    public ResponseEntity<BookingView> book(
        @AuthenticationPrincipal HotelUser user,
        @Valid @RequestBody NewBooking request
    ) {
        BookingView booking = bookings.book(user.getId(), request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequestUri()
            .path("/{id}")
            .buildAndExpand(booking.id())
            .toUri();
        return ResponseEntity.created(location).body(booking);
    }

    @GetMapping
    public List<BookingView> bookingsOf(@AuthenticationPrincipal HotelUser user) {
        if (user.getRole() == Role.STAFF) {
            return bookings.allBookings();
        }
        return bookings.bookingsOf(user.getId());
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancel(
        @PathVariable Long bookingId,
        @AuthenticationPrincipal HotelUser user
    ) {
        bookings.cancel(bookingId, user.getId(), user.getRole());
        return ResponseEntity.noContent().build();
    }
}
