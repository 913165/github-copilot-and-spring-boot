package totals;

import java.util.List;
import java.util.stream.Collectors;

public class NameLine {
    public static void main(String[] args) {
        List<String> names = List.of("Tara", "Jacob", "Nathan");

        String line = names.stream()
                .collect(Collectors.joining(" | ", "Team: ",
                        " (" + names.size() + " people)"));

        System.out.println(line);
    }
}
