package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookShelf {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>(List.of(
                new Book("The Hobbit", 310),
                new Book("Matilda", 240),
                new Book("The Little Prince", 96)
        ));

        Collections.sort(books);

        for (Book book : books) {
            System.out.println(book.title() + ": "
                    + book.pages() + " pages");
        }
    }
}
