package ownexceptions;

public class Cinema {
    private int freeSeats = 6;

    public void book(String name, int seats) {
        if (seats > freeSeats) {
            throw new NotEnoughSeatsException(seats, freeSeats);
        }

        freeSeats -= seats;
        System.out.println(name + " booked " + seats + " seats");
    }
}
