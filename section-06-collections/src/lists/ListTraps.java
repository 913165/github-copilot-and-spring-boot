package lists;

import java.util.ArrayList;
import java.util.List;

public class ListTraps {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>();
        marks.add(10);
        marks.add(20);
        marks.add(30);

        marks.remove(1);
        System.out.println(marks);

        marks.remove(Integer.valueOf(30));
        System.out.println(marks);

        List<String> days = List.of("Monday", "Tuesday");
        days.add("Sunday");
    }
}
