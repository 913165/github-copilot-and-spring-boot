package updates;

import java.util.List;
import java.util.Map;

public class VarDemo {
    public static void main(String[] args) {
        var cities = Map.of("London", List.of("Jennifer", "Lily"));
        var title = "Cities and names";

        System.out.println(title);
        for (var entry : cities.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
