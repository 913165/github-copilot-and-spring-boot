package patterns;

public sealed interface Payment permits Card, Cash, Upi {
}
