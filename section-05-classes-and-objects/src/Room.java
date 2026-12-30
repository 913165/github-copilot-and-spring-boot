public class Room {
    protected String guest;
    private int price;

    public Room(String guest, int price) {
        this.guest = guest;
        this.price = price;
    }

    public int bill(int nights) {
        return price * nights;
    }

    public void show(int nights) {
        System.out.println("Guest: " + guest);
        System.out.println("Bill: Rs. " + bill(nights));
    }
}
