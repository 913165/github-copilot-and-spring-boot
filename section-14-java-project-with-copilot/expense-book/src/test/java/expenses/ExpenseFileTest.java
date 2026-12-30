package expenses;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpenseFileTest {
    @TempDir
    Path directory;

    @Test
    void savesAndLoadsExpenses() throws IOException {
        ExpenseFile file = new ExpenseFile(directory.resolve("expenses.txt"));
        Expense bread = new Expense(LocalDate.of(2027, 1, 5),
                Category.FOOD, "Bread; milk", 60);
        Expense bus = new Expense(LocalDate.of(2027, 1, 6),
                Category.TRAVEL, "Bus", 20);

        file.save(List.of(bread, bus));

        Expense expectedBread = new Expense(LocalDate.of(2027, 1, 5),
                Category.FOOD, "Bread, milk", 60);
        assertEquals(List.of(expectedBread, bus), file.load());
    }

    @Test
    void missingFileReturnsEmptyList() throws IOException {
        ExpenseFile file = new ExpenseFile(directory.resolve("missing.txt"));
        assertTrue(file.load().isEmpty());
    }
}
