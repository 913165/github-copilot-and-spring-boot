package threads;

import java.util.concurrent.locks.ReentrantLock;

public class LikeCounter {
    private int likes;
    private final ReentrantLock lock = new ReentrantLock();

    public void add() {
        lock.lock();
        try {
            likes++;
        } finally {
            lock.unlock();
        }
    }

    public int get() {
        lock.lock();
        try {
            return likes;
        } finally {
            lock.unlock();
        }
    }
}
