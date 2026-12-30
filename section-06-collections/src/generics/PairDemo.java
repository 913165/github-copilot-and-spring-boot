package generics;

public class PairDemo {
    public static void main(String[] args) {
        Pair<String, Integer> firstPair = new Pair<>("Sophia", 91);
        Pair<String, Boolean> secondPair = new Pair<>("Edward", true);

        System.out.println(firstPair.first());
        System.out.println(firstPair.second());
        System.out.println(secondPair.first());
        System.out.println(secondPair.second());
    }
}
