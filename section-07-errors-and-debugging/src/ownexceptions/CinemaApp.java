package ownexceptions;

public class CinemaApp {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();

        try {
            cinema.book("Alice", 4);
            cinema.book("Thomas", 5);
        } catch (NotEnoughSeatsException exception) {
            System.out.println(exception.getMessage());
            System.out.println("Tip: "
                    + exception.getFree() + " seats are free");
        }
    }
}
