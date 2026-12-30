public class SeatBooking {
    static boolean[][] seats = new boolean[3][5];

    public static void bookSeat(int rowNumber, int seatNumber) {
        if (rowNumber < 1 || rowNumber > seats.length
                || seatNumber < 1 || seatNumber > seats[0].length) {
            System.out.println("No such seat.");
            return;
        }

        if (seats[rowNumber - 1][seatNumber - 1]) {
            System.out.println("Already booked.");
            return;
        }

        seats[rowNumber - 1][seatNumber - 1] = true;
        System.out.println("Seat booked.");
    }

    public static void printSeats() {
        for (int row = 0; row < seats.length; row++) {
            System.out.print("Row " + (row + 1) + ": ");
            for (int seat = 0; seat < seats[row].length; seat++) {
                if (seats[row][seat]) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        bookSeat(1, 2);
        bookSeat(3, 5);
        bookSeat(4, 1);
        bookSeat(1, 2);
        printSeats();
    }
}
