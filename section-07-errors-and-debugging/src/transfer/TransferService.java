package transfer;

public class TransferService {
    public void send(Account from, Account to, int amount) {
        if (amount <= 0) {
            throw new TransferException("Amount must be positive");
        }
        if (from == to) {
            throw new TransferException("Accounts must be different");
        }
        if (from.getBalance() < amount) {
            throw new TransferException("Balance is too small");
        }

        from.withdraw(amount);
        to.deposit(amount);
        System.out.println(from.getOwner() + " sent " + amount
                + " to " + to.getOwner());
    }
}
