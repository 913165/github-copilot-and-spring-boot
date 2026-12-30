package streams;

import java.util.stream.Stream;

public class StreamTwice {
    public static void main(String[] args) {
        Stream<String> names = Stream.of("Ishaan", "Molly");

        System.out.println(names.count());
        names.forEach(System.out::println);
    }
}
