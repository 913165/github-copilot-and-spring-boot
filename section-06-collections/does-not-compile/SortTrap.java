package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortTrap {
    public static void main(String[] args) {
        List<Player> players = new ArrayList<>();
        players.add(new Player("Ava", 100, 25));
        players.add(new Player("Ben", 85, 22));

        Collections.sort(players);
    }
}
