package transfer;

public class TransferApp {
    public static void trySend(TransferService service,
                               Account from, Account to, int amount) {
        try {
            service.send(from, to, amount);
        } catch (TransferException exception) {
            System.out.println("Failed: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        Account olivia = new Account("Olivia", 5000);
        Account william = new Account("William", 1000);
        TransferService service = new TransferService();

        trySend(service, olivia, william, 2000);
        trySend(service, olivia, william, 9000);
        trySend(service, william, olivia, -50);
        trySend(service, olivia, olivia, 100);

        System.out.println("Olivia: " + olivia.getBalance());
        System.out.println("William: " + william.getBalance());
        System.out.println("Total: "
                + (olivia.getBalance() + william.getBalance()));
    }
}
