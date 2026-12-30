package expenses;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseFile {
    private final Path path;

    public ExpenseFile(Path path) {
        this.path = path;
    }

    public void save(List<Expense> expenses) throws IOException {
        List<String> lines = expenses.stream()
                .map(e -> e.date() + ";" + e.category() + ";"
                        + e.text().replace(';', ',') + ";" + e.amount())
                .toList();
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public List<Expense> load() throws IOException {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (NoSuchFileException ex) {
            return List.of();
        }

        List<Expense> expenses = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(";", -1);
            if (parts.length != 4) {
                throw new IOException("Invalid expense line: " + line);
            }
            try {
                expenses.add(new Expense(LocalDate.parse(parts[0]),
                        Category.valueOf(parts[1]), parts[2],
                        Integer.parseInt(parts[3])));
            } catch (IllegalArgumentException | DateTimeException ex) {
                throw new IOException("Invalid expense line: " + line, ex);
            }
        }
        return expenses;
    }
}
