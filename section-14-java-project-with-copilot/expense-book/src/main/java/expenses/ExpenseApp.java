package expenses;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class ExpenseApp {
    public static void main(String[] args) throws IOException {
        ExpenseBook book = new ExpenseBook();
        ExpenseFile file = new ExpenseFile(Path.of("expenses.txt"));
        for (Expense expense : file.load()) {
            book.add(expense);
        }
        try (Scanner scanner = new Scanner(System.in)) {
            new Menu(book, scanner, file).run();
        }
        file.save(book.all());
    }
}
