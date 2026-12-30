public class CardDemo {
    public static void main(String[] args) {
        TravelCard meera = new TravelCard();
        meera.owner = "Meera";
        meera.recharge(200);

        TravelCard jack = new TravelCard();
        jack.owner = "Jack";
        jack.recharge(50);

        meera.ride(60);
        jack.ride(60);

        meera.show();
        jack.show();
    }
}
