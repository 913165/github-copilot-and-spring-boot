package sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PlayerRanking {
    public static void main(String[] args) {
        List<Player> players = new ArrayList<>(List.of(
                new Player("Henry", 540, 31),
                new Player("Tom", 610, 28),
                new Player("Jack", 540, 24),
                new Player("Sam", 480, 35)
        ));

        players.sort(Comparator.comparingInt(Player::runs)
                .reversed()
                .thenComparing(Comparator
                        .comparingInt(Player::age)
                        .reversed()));

        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            System.out.println((i + 1) + ". " + player.name()
                    + ", runs: " + player.runs()
                    + ", age: " + player.age());
        }
    }
}
