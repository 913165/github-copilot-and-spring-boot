package expenses;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Scanner;

public class Menu {
    private final ExpenseBook book;
    private final Scanner scanner;
    private final ExpenseFile file;
    public Menu(ExpenseBook book, Scanner scanner, ExpenseFile file) {
        this.book = book;
        this.scanner = scanner;
        this.file = file;
    }
    public void run() {
        System.out.println("1 Add 2 List 3 Delete 4 Report 0 Exit");
        while (scanner.hasNextLine()) {
            try {
                switch (scanner.nextLine().trim()) {
                    case "1" -> add();
                    case "2" -> list();
                    case "3" -> delete();
                    case "4" -> System.out.println(Report.create(book.all(),
                            YearMonth.parse(read("Month (yyyy-MM): "))));
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Please try again: Unknown choice");
                }
            } catch (IllegalArgumentException | DateTimeException ex) {
                System.out.println("Please try again: " + ex.getMessage());
            }
            System.out.println("1 Add 2 List 3 Delete 4 Report 0 Exit");
        }
    }
    private void add() {
        String category = read("Category: ");
        String text = read("Text: ");
        int amount = Integer.parseInt(read("Amount: "));
        book.add(new Expense(LocalDate.now(), Category.valueOf(category.trim()),
                text, amount));
        save();
    }
    private void list() {
        int i = 1;
        for (Expense e : book.all()) {
            System.out.printf("%d %s %s %s %d%n", i++, e.date(), e.category(),
                    e.text(), e.amount());
        }
    }
    private void delete() {
        if (book.remove(Integer.parseInt(read("Number: ")))) {
            save();
            System.out.println("Removed.");
        } else {
            System.out.println("No expense with that number.");
        }
    }
    private void save() {
        try {
            file.save(book.all());
        } catch (IOException ex) {
            System.out.println("Could not save: " + ex.getMessage());
        }
    }
    private String read(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
