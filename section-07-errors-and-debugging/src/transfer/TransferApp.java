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
        Account ananya = new Account("Ananya", 5000);
        Account william = new Account("William", 1000);
        TransferService service = new TransferService();

        trySend(service, ananya, william, 2000);
        trySend(service, ananya, william, 9000);
        trySend(service, william, ananya, -50);
        trySend(service, ananya, ananya, 100);

        System.out.println("Ananya: " + ananya.getBalance());
        System.out.println("William: " + william.getBalance());
        System.out.println("Total: " + (ananya.getBalance() + william.getBalance()));
    }
}
