package threads;

public class MoneyTransfer {
    static void transfer(Account from, Account to, int amount)
            throws InterruptedException {
        Account first = from.id < to.id ? from : to;
        Account second = from.id < to.id ? to : from;
        synchronized (first) {
            Thread.sleep(100);
            synchronized (second) {
                from.balance -= amount;
                to.balance += amount;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account first = new Account(1, 100);
        Account second = new Account(2, 100);
        Thread one = new Thread(() -> {
            try { transfer(first, second, 10); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread two = new Thread(() -> {
            try { transfer(second, first, 10); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println("Done");
    }
}
