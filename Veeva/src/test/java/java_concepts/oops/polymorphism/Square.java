package java_concepts.oops.polymorphism;

public class Square extends Shape {
    private final double side;
    public Square(double side) {
        requireNonNegative(side);
        this.side = side;
    }
    @Override public double area() { return side * side; }
}
