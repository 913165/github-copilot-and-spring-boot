package expenses;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReportTest {
    @Test
    void reportsEmptyMonth() {
        assertTrue(Report.create(List.of(), YearMonth.of(2027, 1))
                .contains("No expenses in 2027-01"));
    }

    @Test
    void countsOnlyTheRightMonth() {
        List<Expense> expenses = List.of(
                new Expense(LocalDate.of(2027, 1, 5), Category.FOOD, "Bread", 10),
                new Expense(LocalDate.of(2026, 1, 5), Category.FOOD, "Old", 90));
        String report = Report.create(expenses, YearMonth.of(2027, 1));
        assertTrue(report.contains("Total: 10"));
        assertTrue(report.contains("Bread"));
        assertFalse(report.contains("Old"));
    }

    @Test
    void reportsTotal() {
        List<Expense> expenses = List.of(
                new Expense(LocalDate.of(2027, 1, 5), Category.FOOD, "Bread", 10),
                new Expense(LocalDate.of(2027, 1, 6), Category.FUN, "Film", 5));
        assertTrue(Report.create(expenses, YearMonth.of(2027, 1))
                .contains("Total: 15"));
    }
}
