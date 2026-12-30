package expenses;

import java.time.LocalDate;

public record Expense(LocalDate date, Category category, String text, int amount) {
    public Expense {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("text must not be blank");
        }
        if (amount < 1) {
            throw new IllegalArgumentException("amount must be at least 1");
        }
    }
}
