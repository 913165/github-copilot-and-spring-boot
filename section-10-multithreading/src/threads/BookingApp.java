package threads;

public class BookingApp {
    public static void main(String[] args) throws InterruptedException {
        TicketOffice office = new TicketOffice();
        String[] names = {
            "Asha", "Ben", "Chloe", "Dev",
            "Ella", "Farhan", "Grace", "Harish"
        };
        Thread[] customers = new Thread[names.length];
        for (int i = 0; i < names.length; i++) {
            String name = names[i];
            customers[i] = new Thread(() -> office.book(name));
            customers[i].start();
        }
        for (Thread customer : customers) {
            customer.join();
        }
        System.out.println("Seats left " + office.getSeats());
    }
}
