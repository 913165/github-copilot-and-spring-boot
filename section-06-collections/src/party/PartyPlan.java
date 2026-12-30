package party;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PartyPlan {
    public static void main(String[] args) {
        List<String> guests = new ArrayList<>();
        guests.add("Neha");
        guests.add("James");
        guests.add("Arjun");
        guests.add("Emma");

        Set<String> cities = new HashSet<>();
        cities.add("Mumbai");
        cities.add("Mumbai");
        cities.add("London");

        Map<String, Integer> tables = new HashMap<>();
        tables.put("Neha", 4);
        tables.put("James", 7);

        System.out.println("Guests: " + guests.size());
        System.out.println("Second guest: " + guests.get(1));
        System.out.println("Cities: " + cities.size());
        System.out.println("James's table: " + tables.get("James"));
    }
}
