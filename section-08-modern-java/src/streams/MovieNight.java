package streams;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class MovieNight {
    public static void main(String[] args) {
        List<Movie> movies = List.of(
                new Movie("Blue Moon", 2021, 8.1),
                new Movie("Fast Train", 2018, 6.4),
                new Movie("Old Clock", 2023, 7.9),
                new Movie("Last Mango", 2024, 8.8),
                new Movie("Paper Boat", 2016, 7.2)
        );

        List<String> titles = movies.stream()
                .filter(movie -> movie.rating() >= 7.5)
                .sorted(Comparator.comparingDouble(Movie::rating).reversed())
                .map(movie -> movie.title().toUpperCase(Locale.ROOT))
                .toList();

        System.out.println(titles);
    }
}
