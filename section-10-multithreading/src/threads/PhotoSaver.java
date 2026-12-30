package threads;

import java.time.Duration;

public class PhotoSaver {
    public static void main(String[] args) throws InterruptedException {
        Thread saver = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    Thread.sleep(500);
                    System.out.println("Photo " + i + " saved");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        saver.start();
        boolean finished = saver.join(Duration.ofSeconds(5));
        System.out.println(finished ? "All photos are saved" : "Still working");
    }
}
