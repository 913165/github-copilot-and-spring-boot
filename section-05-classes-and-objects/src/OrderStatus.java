public enum OrderStatus {
    PLACED(40),
    COOKING(25),
    PACKED(15),
    ON_THE_WAY(10),
    DELIVERED(0);

    private final int minutesLeft;

    OrderStatus(int minutesLeft) {
        this.minutesLeft = minutesLeft;
    }

    public int getMinutesLeft() {
        return minutesLeft;
    }
}
