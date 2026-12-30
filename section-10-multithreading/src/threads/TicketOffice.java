package threads;

public class TicketOffice {
    private int seats = 5;

    public synchronized void book(String name) {
        if (seats > 0) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            seats--;
            System.out.println(name + ": " + seats + " seats left");
        } else {
            System.out.println(name + ": sold out");
        }
    }

    public synchronized int getSeats() {
        return seats;
    }
}
