package java_concepts.oops.polymorphism;

public abstract class Shape {
    public abstract double area();
    protected static void requireNonNegative(double value) {
        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException("Dimension must be finite and non-negative");
        }
    }
}
