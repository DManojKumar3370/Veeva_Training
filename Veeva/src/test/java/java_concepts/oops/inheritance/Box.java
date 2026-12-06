package java_concepts.oops.inheritance;

public class Box {
    private final double length;
    private final double width;
    private final double height;
    public Box() { this(0, 0, 0); }
    public Box(double side) { this(side, side, side); }
    public Box(double length, double width, double height) {
        if (length < 0 || width < 0 || height < 0) {
            throw new IllegalArgumentException("Dimensions cannot be negative");
        }
        this.length = length;
        this.width = width;
        this.height = height;
    }
    public Box(Box original) { this(original.length, original.width, original.height); }
    public double volume() { return length * width * height; }
}
