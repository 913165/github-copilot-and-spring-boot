package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class VisitorBook {
    private static final Path PATH = Path.of("visitors.txt");

    static void add(String name) throws IOException {
        Files.writeString(
                PATH,
                name + System.lineSeparator(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    static void show() throws IOException {
        var lines = Files.readAllLines(PATH);
        for (int i = 0; i < lines.size(); i++) {
            System.out.println((i + 1) + ". " + lines.get(i));
        }
    }

    public static void main(String[] args) throws IOException {
        add("Rohan");
        add("Emily");
        show();
    }
}
