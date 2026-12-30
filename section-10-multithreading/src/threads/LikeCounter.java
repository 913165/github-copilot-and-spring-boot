package threads;

public class LikeCounter {
    private int likes;

    public void add() {
        likes++;
    }

    public int get() {
        return likes;
    }
}
