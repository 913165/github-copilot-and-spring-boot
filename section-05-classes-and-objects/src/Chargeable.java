public interface Chargeable {
    void charge(int minutes);

    default void showFull() {
        System.out.println("Battery is full.");
    }
}
