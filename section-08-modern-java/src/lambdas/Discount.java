package lambdas;

@FunctionalInterface
public interface Discount {
    int apply(int price);
}
