package com.pethotel;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RoomService {
    private final RoomRepository rooms;

    public RoomService(RoomRepository rooms) {
        this.rooms = rooms;
    }

    @Transactional(readOnly = true)
    public List<RoomView> freeRooms(
        Species species, LocalDate checkIn, LocalDate checkOut
    ) {
        Objects.requireNonNull(species);
        Objects.requireNonNull(checkIn);
        Objects.requireNonNull(checkOut);
        if (!checkOut.isAfter(checkIn)) {
            throw new InvalidStayException();
        }
        return rooms.findFreeRooms(
            species, checkIn, checkOut, BookingStatus.BOOKED
        ).stream().map(RoomView::from).toList();
    }
}
