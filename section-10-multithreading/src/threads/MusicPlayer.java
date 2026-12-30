package threads;

public class MusicPlayer {
    static volatile boolean playing = true;

    public static void main(String[] args) throws InterruptedException {
        Thread player = new Thread(() -> {
            while (playing) {
            }
            System.out.println("Music stopped");
        });
        player.start();
        Thread.sleep(1000);
        playing = false;
        System.out.println("Stop pressed");
    }
}
