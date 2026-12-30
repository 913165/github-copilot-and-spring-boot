package sets;

import java.util.HashSet;
import java.util.Set;

public class StampAlbum {
    static class PlainStamp {
        private final String country;
        private final int year;

        PlainStamp(String country, int year) {
            this.country = country;
            this.year = year;
        }
    }

    record Stamp(String country, int year) {}

    public static void main(String[] args) {
        Set<PlainStamp> plainStamps = new HashSet<>();
        plainStamps.add(new PlainStamp("India", 1994));
        plainStamps.add(new PlainStamp("India", 1994));

        Set<Stamp> stamps = new HashSet<>();
        stamps.add(new Stamp("India", 1994));
        stamps.add(new Stamp("India", 1994));

        System.out.println("PlainStamp count: " + plainStamps.size());
        System.out.println("Stamp record count: " + stamps.size());
    }
}
