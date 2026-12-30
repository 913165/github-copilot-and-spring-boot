package com.pethotel;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RoomRepository extends JpaRepository<Room, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select r from Room r where r.id = :id")
    Optional<Room> findByIdForUpdate(@Param("id") Long id);

    @Query("""
        select r from Room r
        where r.species = :species
          and not exists (
              select b.id from Booking b
              where b.room = r
                and b.status = :status
                and b.checkIn < :checkOut
                and b.checkOut > :checkIn
          )
        order by r.nightlyPriceRupees, r.id
        """)
    List<Room> findFreeRooms(
        @Param("species") Species species,
        @Param("checkIn") LocalDate checkIn,
        @Param("checkOut") LocalDate checkOut,
        @Param("status") BookingStatus status
    );
}
