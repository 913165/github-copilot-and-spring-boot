package choosing;

import java.util.ArrayList;
import java.util.HashSet;

public class SpeedTest {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        HashSet<Integer> hashSet = new HashSet<>();

        for (int i = 0; i < 200000; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }

        long arrayStart = System.nanoTime();
        for (int i = 0; i < 20000; i++) {
            if (!arrayList.contains(199999)) {
                throw new IllegalStateException();
            }
        }
        long arrayMillis =
                (System.nanoTime() - arrayStart) / 1_000_000;

        long setStart = System.nanoTime();
        for (int i = 0; i < 20000; i++) {
            if (!hashSet.contains(199999)) {
                throw new IllegalStateException();
            }
        }
        long setMillis =
                (System.nanoTime() - setStart) / 1_000_000;

        System.out.println("ArrayList: " + arrayMillis + " ms");
        System.out.println("HashSet: " + setMillis + " ms");
    }
}
