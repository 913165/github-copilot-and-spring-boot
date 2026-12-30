package sets;

import java.util.Set;
import java.util.TreeSet;

public class Clubs {
    public static void main(String[] args) {
        Set<String> chess = new TreeSet<>(
                Set.of("Sarah", "Oliver", "Lucas"));
        Set<String> music = new TreeSet<>(
                Set.of("Oliver", "Lucas", "Grace"));

        Set<String> both = new TreeSet<>(chess);
        both.retainAll(music);

        Set<String> onlyChess = new TreeSet<>(chess);
        onlyChess.removeAll(music);

        Set<String> allMembers = new TreeSet<>(chess);
        allMembers.addAll(music);

        System.out.println("In both clubs: " + both);
        System.out.println("Only in chess: " + onlyChess);
        System.out.println("All members: " + allMembers);
    }
}
