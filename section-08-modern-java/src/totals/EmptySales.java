package totals;

import java.util.List;

public class EmptySales {
    public static void main(String[] args) {
        List<Integer> amounts = List.of();

        System.out.println(amounts.stream().mapToInt(Integer::intValue).sum());
        System.out.println(amounts.stream().mapToInt(Integer::intValue)
                .average().getAsDouble());
    }
}
