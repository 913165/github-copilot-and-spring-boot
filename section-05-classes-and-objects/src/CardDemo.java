public class CardDemo {
    public static void main(String[] args) {
        TravelCard sarah = new TravelCard();
        sarah.owner = "Sarah";
        sarah.recharge(200);

        TravelCard jack = new TravelCard();
        jack.owner = "Jack";
        jack.recharge(50);

        sarah.ride(60);
        jack.ride(60);

        sarah.show();
        jack.show();
    }
}
