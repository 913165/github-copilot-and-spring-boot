package expenses;

import java.time.YearMonth;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Report {
    public static String create(List<Expense> expenses, YearMonth month) {
        List<Expense> selected = expenses.stream()
                .filter(e -> YearMonth.from(e.date()).equals(month)).toList();
        if (selected.isEmpty()) return "No expenses in " + month;
        long total = selected.stream().mapToLong(Expense::amount).sum();
        Map<Category, Long> totals = selected.stream().collect(
                Collectors.groupingBy(Expense::category,
                        () -> new EnumMap<>(Category.class),
                        Collectors.summingLong(Expense::amount)));
        String categories = Arrays.stream(Category.values())
                .sorted(Comparator.comparingLong(
                        (Category c) -> totals.getOrDefault(c, 0L)).reversed())
                .map(c -> c + ": " + totals.getOrDefault(c, 0L))
                .collect(Collectors.joining("\n"));
        Expense biggest = selected.stream()
                .max(Comparator.comparingInt(Expense::amount)).orElseThrow();
        return """
                Month: %s
                Total: %d
                %s
                Biggest expense: %s (%d)
                """.formatted(month, total, categories, biggest.text(),
                biggest.amount()).stripTrailing();
    }
}
