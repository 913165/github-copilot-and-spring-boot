package maps;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CityGroups {
    static void add(Map<String, List<String>> groups,
                    String city, String name) {
        groups.computeIfAbsent(city, key -> new ArrayList<>())
                .add(name);
    }

    public static void main(String[] args) {
        Map<String, List<String>> groups = new TreeMap<>();

        add(groups, "Mumbai", "Adam");
        add(groups, "London", "Lucy");
        add(groups, "Mumbai", "Sophia");
        add(groups, "London", "Harry");

        for (Map.Entry<String, List<String>> entry
                : groups.entrySet()) {
            System.out.println(entry.getKey()
                    + ": " + entry.getValue());
        }
    }
}
