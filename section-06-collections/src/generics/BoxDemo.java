package generics;

public class BoxDemo {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.put("Gold ring");

        Box<Integer> integerBox = new Box<>();
        integerBox.put(500);

        System.out.println(stringBox.get());
        System.out.println(integerBox.get());
    }
}
