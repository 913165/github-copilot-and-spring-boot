package threads;

public class AlarmClock {
    public static void main(String[] args) throws InterruptedException {
        Thread alarm = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    System.out.println("Ring!");
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Alarm off");
        });
        alarm.start();
        Thread.sleep(1800);
        alarm.interrupt();
    }
}
