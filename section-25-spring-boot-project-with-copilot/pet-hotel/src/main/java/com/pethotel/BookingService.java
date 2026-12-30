package com.pethotel;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {
    private final RoomRepository rooms;
    private final AppUserRepository users;
    private final BookingRepository bookings;
    private final Clock clock;

    public BookingService(
        RoomRepository rooms,
        AppUserRepository users,
        BookingRepository bookings,
        Clock clock
    ) {
        this.rooms = rooms;
        this.users = users;
        this.bookings = bookings;
        this.clock = clock;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public BookingView book(Long userId, NewBooking request) {
        Objects.requireNonNull(userId);
        Objects.requireNonNull(request);
        validateDates(request);

        Room room = rooms.findByIdForUpdate(request.roomId())
            .orElseThrow(() -> new RoomNotFoundException(request.roomId()));
        if (room.getSpecies() != request.species()) {
            throw new SpeciesMismatchException();
        }
        if (hasOverlap(room.getId(), request)) {
            throw new OverlappingBookingException();
        }

        AppUser user = users.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));
        Booking booking = new Booking(
            user, room, request.petName(), request.checkIn(), request.checkOut()
        );
        return BookingView.from(bookings.save(booking), false);
    }

    @Transactional
    public void cancel(Long bookingId, Long userId, Role role) {
        Booking booking = bookings.findById(bookingId)
            .orElseThrow(() -> new BookingNotFoundException(bookingId));
        if (role != Role.STAFF && !booking.getAppUser().getId().equals(userId)) {
            throw new BookingNotFoundException(bookingId);
        }
        booking.cancel();
    }

    @Transactional(readOnly = true)
    public List<BookingView> bookingsOf(Long userId) {
        return bookings.findByAppUser_Id(userId).stream()
            .map(booking -> BookingView.from(booking, false))
            .toList();
    }

    @Transactional(readOnly = true)
    public List<BookingView> allBookings() {
        return bookings.findAll().stream()
            .map(booking -> BookingView.from(booking, true))
            .toList();
    }

    private void validateDates(NewBooking request) {
        if (request.checkIn().isBefore(LocalDate.now(clock))) {
            throw new PastCheckInException();
        }
        if (!request.checkOut().isAfter(request.checkIn())) {
            throw new InvalidStayException();
        }
    }

    private boolean hasOverlap(Long roomId, NewBooking request) {
        return bookings
            .existsByRoom_IdAndStatusAndCheckInLessThanAndCheckOutGreaterThan(
                roomId, BookingStatus.BOOKED,
                request.checkOut(), request.checkIn()
            );
    }
}
