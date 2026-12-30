package sorting;

public record Book(String title, int pages)
        implements Comparable<Book> {
    @Override
    public int compareTo(Book other) {
        return Integer.compare(pages, other.pages());
    }
}
