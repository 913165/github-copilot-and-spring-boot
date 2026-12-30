package lambdas;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FourHelpers {
    public static void main(String[] args) {
        Predicate<String> longerThanFive = text -> text.length() > 5;
        Function<String, Integer> length = text -> text.length();
        Consumer<String> greet = text -> System.out.println("Hello " + text);
        Supplier<String> guest = () -> "Guest";

        String name = "Shreya";
        System.out.println(longerThanFive.test(name));
        System.out.println(length.apply(name));
        greet.accept(name);
        System.out.println(guest.get());
    }
}
