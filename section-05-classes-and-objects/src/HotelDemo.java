public class HotelDemo {
    public static void main(String[] args) {
        Room rohanRoom = new Room("Rohan", 2000);
        DeluxeRoom emilyRoom = new DeluxeRoom("Emily", 3000);

        rohanRoom.show(2);
        emilyRoom.show(2);
        emilyRoom.bookPool("7 am");
    }
}
