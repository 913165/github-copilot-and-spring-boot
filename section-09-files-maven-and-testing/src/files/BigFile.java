package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BigFile {
    public static void main(String[] args) throws IOException {
        try (var lines = Files.lines(Path.of("sales.csv"))) {
            long count = lines.filter(line -> line.contains("Mumbai")).count();
            System.out.println(count);
        }
    }
}
