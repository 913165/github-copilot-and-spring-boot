package optionals;

import java.util.Optional;

public class OptionalTrap {
    public static void main(String[] args) {
        Optional<String> nickname = Optional.empty();
        System.out.println(nickname.get());
    }
}
