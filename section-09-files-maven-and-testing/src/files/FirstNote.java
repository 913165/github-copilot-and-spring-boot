package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FirstNote {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("note.txt");
        Files.writeString(path, "Buy milk");
        String text = Files.readString(path);
        System.out.println("From the file: " + text);
    }
}
