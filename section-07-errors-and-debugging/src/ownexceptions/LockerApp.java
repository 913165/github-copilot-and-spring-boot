package ownexceptions;

public class LockerApp {
    public static void main(String[] args) {
        Locker locker = new Locker();
        try {
            locker.open(1111);
        } catch (WrongPinException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
