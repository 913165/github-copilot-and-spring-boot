package streams;

import java.util.List;
import java.util.stream.Stream;

public class StreamSteps {
    public static void main(String[] args) {
        List<Integer> result = Stream.of(1, 2, 3, 4)
                .filter(number -> {
                    System.out.println("Check " + number);
                    return number % 2 == 0;
                })
                .map(number -> {
                    System.out.println("Change " + number);
                    return number * 10;
                })
                .toList();

        System.out.println(result);
    }
}
