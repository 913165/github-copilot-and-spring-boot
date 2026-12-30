public class FoodOrder {
    private String customer;
    private OrderStatus status;

    public FoodOrder(String customer) {
        this.customer = customer;
        this.status = OrderStatus.PLACED;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public String message() {
        return switch (status) {
            case PLACED -> "Your order is placed!";
            case COOKING -> "Your food is cooking!";
            case PACKED -> "Your food is packed!";
            case ON_THE_WAY -> "Your order is on the way!";
            case DELIVERED -> "Your order has arrived!";
        };
    }

    public void show() {
        System.out.println(customer + ": " + message() + " " + status.getMinutesLeft() + " minutes left");
    }
}
