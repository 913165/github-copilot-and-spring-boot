package generics;

public class OldBox {
    private Object item;

    public void put(Object item) {
        this.item = item;
    }

    public Object get() {
        return item;
    }

    public static void main(String[] args) {
        OldBox box = new OldBox();
        box.put(500);

        String value = (String) box.get();
        System.out.println(value);
    }
}
