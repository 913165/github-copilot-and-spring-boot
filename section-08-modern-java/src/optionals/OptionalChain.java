package optionals;

import java.util.Locale;
import java.util.Optional;

public class OptionalChain {
    static String show(Optional<String> text) {
        return text.map(String::strip)
                .filter(value -> !value.isEmpty())
                .map(value -> value.toUpperCase(Locale.ROOT))
                .orElse("NOBODY");
    }

    public static void main(String[] args) {
        System.out.println(show(Optional.of(" lily ")));
        System.out.println(show(Optional.of(" ")));
        System.out.println(show(Optional.ofNullable(null)));
    }
}
