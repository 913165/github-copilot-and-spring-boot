package expenses;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExpenseBookTest {
    @Test
    void addsExpense() {
        ExpenseBook book = new ExpenseBook();
        Expense expense = new Expense(LocalDate.of(2027, 1, 5),
                Category.FOOD, "Bread", 10);
        book.add(expense);
        assertTrue(book.all().contains(expense));
    }

    @Test
    void rejectsMissingNumbers() {
        ExpenseBook book = new ExpenseBook();
        assertFalse(book.remove(0));
        assertFalse(book.remove(5));
    }

    @Test
    void listsByDate() {
        ExpenseBook book = new ExpenseBook();
        Expense later = new Expense(LocalDate.of(2027, 1, 6),
                Category.FOOD, "Later", 10);
        Expense earlier = new Expense(LocalDate.of(2027, 1, 5),
                Category.FOOD, "Earlier", 10);
        book.add(later);
        book.add(earlier);
        assertEquals(earlier, book.all().get(0));
        assertEquals(later, book.all().get(1));
    }
}
