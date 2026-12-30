package pools;

public class InvoiceMaker {
    public String makeInvoice(Order order) throws InterruptedException {
        if (order.amount() == 0) {
            throw new IllegalArgumentException(
                    "Amount is missing for " + order.customer());
        }
        Thread.sleep(500);
        return "INV " + order.customer() + " Rs " + order.amount();
    }
}
