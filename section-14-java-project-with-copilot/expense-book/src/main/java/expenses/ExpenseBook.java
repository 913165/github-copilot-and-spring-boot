package expenses;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ExpenseBook {
    private final List<Expense> expenses = new ArrayList<>();

    public void add(Expense expense) {
        expenses.add(expense);
    }

    public List<Expense> all() {
        List<Expense> sorted = expenses.stream()
                .sorted(Comparator.comparing(Expense::date)).toList();
        return new ArrayList<>(sorted);
    }

    public boolean remove(int number) {
        List<Expense> sorted = all();
        if (number < 1 || number > sorted.size()) return false;
        return expenses.remove(sorted.get(number - 1));
    }
}
