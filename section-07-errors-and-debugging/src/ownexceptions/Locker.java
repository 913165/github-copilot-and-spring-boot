package ownexceptions;

public class Locker {
    public void open(int pin) throws WrongPinException {
        if (pin != 4821) {
            throw new WrongPinException("Wrong pin");
        }

        System.out.println("Locker opened");
    }
}
