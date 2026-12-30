public class OrderDemo {
    public static void main(String[] args) {
        FoodOrder oliviaOrder = new FoodOrder("Olivia");
        oliviaOrder.setStatus(OrderStatus.COOKING);

        FoodOrder jamesOrder = new FoodOrder("James");
        jamesOrder.setStatus(OrderStatus.ON_THE_WAY);

        oliviaOrder.show();
        jamesOrder.show();

        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status + ": " + status.getMinutesLeft() + " minutes left");
        }
    }
}
