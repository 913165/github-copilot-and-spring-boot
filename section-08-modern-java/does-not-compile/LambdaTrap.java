package lambdas;

import java.util.List;

public class LambdaTrap {
    public static void main(String[] args) {
        int counter = 0;
        List<String> names = List.of("Dev", "Lily");

        names.forEach(name -> counter++);

        System.out.println(counter);
    }
}
