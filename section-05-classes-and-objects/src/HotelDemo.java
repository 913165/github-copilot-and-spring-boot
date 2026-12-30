public class HotelDemo {
    public static void main(String[] args) {
        Room henryRoom = new Room("Henry", 2000);
        DeluxeRoom emilyRoom = new DeluxeRoom("Emily", 3000);

        henryRoom.show(2);
        emilyRoom.show(2);
        emilyRoom.bookPool("7 am");
    }
}
