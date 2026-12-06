package java_concepts.oops.polymorphism;

public class Circle extends Shape {
    private final double radius;
    public Circle(double radius) {
        requireNonNegative(radius);
        this.radius = radius;
    }
    @Override public double area() { return Math.PI * radius * radius; }
}
