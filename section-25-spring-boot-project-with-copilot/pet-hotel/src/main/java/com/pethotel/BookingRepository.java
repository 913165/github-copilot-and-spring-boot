package com.pethotel;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByRoom_IdAndStatusAndCheckInLessThanAndCheckOutGreaterThan(
        Long roomId,
        BookingStatus status,
        LocalDate checkOut,
        LocalDate checkIn
    );

    @EntityGraph(attributePaths = {"room", "appUser"})
    List<Booking> findByAppUser_Id(Long userId);

    @Override
    @EntityGraph(attributePaths = {"room", "appUser"})
    List<Booking> findAll();
}
