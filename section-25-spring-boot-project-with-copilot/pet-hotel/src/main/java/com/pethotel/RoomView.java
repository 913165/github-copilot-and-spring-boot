package com.pethotel;

public record RoomView(
    Long id,
    String name,
    Species species,
    int nightlyPriceRupees
) {
    static RoomView from(Room room) {
        return new RoomView(
            room.getId(), room.getName(), room.getSpecies(),
            room.getNightlyPriceRupees()
        );
    }
}
