public class TravelCard {
    String owner;
    int balance;

    TravelCard(String owner, int balance) {
        this.owner = owner;
        this.balance = balance;
    }

    TravelCard() {
        this("Guest", 0);
    }

    TravelCard(String owner) {
        String cleanName = owner.trim();
        this(cleanName, 50);
    }

    void recharge(int amount) {
        balance += amount;
    }

    void ride(int fare) {
        if (balance >= fare) {
            balance -= fare;
        } else {
            System.out.println("Not enough balance");
        }
    }

    void show() {
        System.out.println(owner + ": " + balance + " rupees");
    }
}
