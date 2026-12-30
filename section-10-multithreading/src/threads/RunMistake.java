package threads;

public class RunMistake {
    public static void main(String[] args) {
        Thread kitchen = new Thread(
                () -> System.out.println(Thread.currentThread().getName()),
                "kitchen");
        kitchen.run();
    }
}
