package report;

import java.time.LocalDate;
import java.util.List;

public class OrderFile {
    public static List<Order> load() {
        String data = """
                2027-01-05;Mumbai;Lamp;1200
                2027-01-09;Leeds;Chair;3400
                2027-01-17;Mumbai;Table;8000
                2027-02-02;Leeds;Lamp;1500
                2027-02-14;Mumbai;Chair;2900
                2027-02-20;Mumbai;Lamp;1300
                """;

        return data.lines()
                .map(line -> line.split(";"))
                .map(parts -> new Order(
                        LocalDate.parse(parts[0]),
                        parts[1],
                        parts[2],
                        Integer.parseInt(parts[3])))
                .toList();
    }
}
