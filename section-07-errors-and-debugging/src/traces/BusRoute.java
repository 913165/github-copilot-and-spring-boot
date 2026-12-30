package traces;

import java.util.List;

public class BusRoute {
    public static void printStop(List<String> stops, int place) {
        System.out.println(stops.get(place));
    }

    public static void main(String[] args) {
        List<String> stops = List.of("Station", "Market", "Airport");
        printStop(stops, 1);
        printStop(stops, 4);
    }
}
