package report;

import java.time.LocalDate;

public record Order(LocalDate date, String city, String product, int amount) {
}
