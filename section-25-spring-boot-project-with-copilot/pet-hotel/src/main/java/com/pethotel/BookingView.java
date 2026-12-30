package com.pethotel;

import java.time.LocalDate;

public record BookingView(
    Long id,
    Long userId,
    String ownerName,
    String ownerPhone,
    Long roomId,
    String roomName,
    String petName,
    LocalDate checkIn,
    LocalDate checkOut,
    int nightlyPriceRupees,
    BookingStatus status,
    long nights,
    long total
) {
    static BookingView from(Booking booking, boolean includePhone) {
        return new BookingView(
            booking.getId(),
            booking.getAppUser().getId(),
            booking.getAppUser().getName(),
            includePhone ? booking.getAppUser().getPhone() : null,
            booking.getRoom().getId(),
            booking.getRoom().getName(),
            booking.getPetName(),
            booking.getCheckIn(),
            booking.getCheckOut(),
            booking.getNightlyPriceRupees(),
            booking.getStatus(),
            booking.nights(),
            booking.total()
        );
    }
}
