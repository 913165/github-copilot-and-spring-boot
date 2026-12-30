package looping;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TaskCleaner {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>(List.of(
                "done: call bank",
                "buy fruits",
                "done: pay rent",
                "book train"
        ));

        Iterator<String> iterator = tasks.iterator();

        while (iterator.hasNext()) {
            String task = iterator.next();
            if (task.startsWith("done:")) {
                System.out.println("Removed: " + task);
                iterator.remove();
            }
        }

        System.out.println(tasks);
    }
}
