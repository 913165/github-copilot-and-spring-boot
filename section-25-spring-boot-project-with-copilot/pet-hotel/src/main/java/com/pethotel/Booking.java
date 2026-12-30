package com.pethotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(name = "pet_name", nullable = false, length = 200)
    private String petName;

    @Column(name = "check_in", nullable = false)
    private LocalDate checkIn;

    @Column(name = "check_out", nullable = false)
    private LocalDate checkOut;

    @Column(name = "nightly_price_rupees", nullable = false)
    private int nightlyPriceRupees;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private BookingStatus status;

    protected Booking() {
    }

    public Booking(AppUser appUser, Room room, String petName,
                   LocalDate checkIn, LocalDate checkOut) {
        this.appUser = Objects.requireNonNull(appUser);
        this.room = Objects.requireNonNull(room);
        this.petName = Objects.requireNonNull(petName);
        this.checkIn = Objects.requireNonNull(checkIn);
        this.checkOut = Objects.requireNonNull(checkOut);
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("Stay must include a night");
        }
        this.nightlyPriceRupees = room.getNightlyPriceRupees();
        this.status = BookingStatus.BOOKED;
    }

    public long nights() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    public long total() {
        return Math.multiplyExact(nights(), (long) nightlyPriceRupees);
    }

    public void cancel() {
        status = BookingStatus.CANCELLED;
    }

    public Long getId() {
        return id;
    }

    public AppUser getAppUser() {
        return appUser;
    }

    public Room getRoom() {
        return room;
    }

    public String getPetName() {
        return petName;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public int getNightlyPriceRupees() {
        return nightlyPriceRupees;
    }

    public BookingStatus getStatus() {
        return status;
    }
}
