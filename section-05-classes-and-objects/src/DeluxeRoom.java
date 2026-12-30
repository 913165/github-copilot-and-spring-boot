public class DeluxeRoom extends Room {
    private static final int BREAKFAST = 300;

    public DeluxeRoom(String guest, int price) {
        super(guest, price);
    }

    @Override
    public int bill(int nights) {
        return super.bill(nights) + BREAKFAST * nights;
    }

    public void bookPool(String time) {
        System.out.println(guest + " booked the pool at " + time);
    }
}
