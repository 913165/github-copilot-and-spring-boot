package queues;

import java.util.ArrayDeque;
import java.util.Queue;

public class CoffeeQueue {
    public static void main(String[] args) {
        Queue<String> line = new ArrayDeque<>();

        line.offer("Priya");
        line.offer("John");
        line.offer("Isha");

        System.out.println("Next: " + line.peek());

        while (!line.isEmpty()) {
            String name = line.poll();
            System.out.println("Served: " + name + ", waiting: " + line.size());
        }

        System.out.println(line.poll());
    }
}
