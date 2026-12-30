package ownexceptions;

public class NotEnoughSeatsException extends RuntimeException {
    private final int wanted;
    private final int free;

    public NotEnoughSeatsException(int wanted, int free) {
        super("Only " + free + " seats free, you want " + wanted);
        this.wanted = wanted;
        this.free = free;
    }

    public int getWanted() {
        return wanted;
    }

    public int getFree() {
        return free;
    }
}
