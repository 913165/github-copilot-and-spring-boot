package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MenuFile {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("menu.txt");

        if (Files.notExists(path)) {
            System.out.println(path.toAbsolutePath());
            return;
        }

        for (String line : Files.readAllLines(path)) {
            System.out.println(line);
        }
    }
}
