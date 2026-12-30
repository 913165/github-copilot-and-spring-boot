public class SameCard {
    public static void main(String[] args) {
        TravelCard sarah = new TravelCard();
        sarah.owner = "Sarah";
        sarah.recharge(200);

        TravelCard spare = sarah;

        spare.ride(60);

        sarah.show();
        spare.show();
    }
}
