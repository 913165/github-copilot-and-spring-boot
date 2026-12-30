public class SameCard {
    public static void main(String[] args) {
        TravelCard meera = new TravelCard();
        meera.owner = "Meera";
        meera.recharge(200);

        TravelCard spare = meera;

        spare.ride(60);

        meera.show();
        spare.show();
    }
}
