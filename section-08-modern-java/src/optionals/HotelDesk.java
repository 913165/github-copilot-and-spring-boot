package optionals;

import java.util.List;
import java.util.Optional;

public class HotelDesk {
    static Optional<Guest> findGuest(List<Guest> guests, String name) {
        return guests.stream()
                .filter(guest -> guest.name().equals(name))
                .findFirst();
    }

    public static void main(String[] args) {
        List<Guest> guests = List.of(
                new Guest("Aditya", 12),
                new Guest("Sophie", 27)
        );

        Optional<Guest> sophie = findGuest(guests, "Sophie");
        Optional<Guest> martin = findGuest(guests, "Martin");

        System.out.println(sophie.map(guest -> Integer.toString(guest.room()))
                .orElse("no room"));
        System.out.println(martin.map(guest -> Integer.toString(guest.room()))
                .orElse("no room"));

        martin.ifPresentOrElse(
                guest -> System.out.println(guest.room()),
                () -> System.out.println("Not found")
        );
    }
}
