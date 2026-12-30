package queues;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoText {
    public static void main(String[] args) {
        Deque<String> actions = new ArrayDeque<>();

        actions.push("typed Hello");
        actions.push("made it bold");
        actions.push("changed colour");

        System.out.println("Undo: " + actions.pop());
        System.out.println("Undo: " + actions.pop());
        System.out.println("Top: " + actions.peek());
    }
}
