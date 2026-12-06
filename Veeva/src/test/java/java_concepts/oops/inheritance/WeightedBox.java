package java_concepts.oops.inheritance;

public class WeightedBox extends Box {
    private final double weight;
    public WeightedBox() { this(0, 0, 0, 0); }
    public WeightedBox(double length, double width, double height, double weight) {
        super(length, width, height);
        if (weight < 0) throw new IllegalArgumentException("Weight cannot be negative");
        this.weight = weight;
    }
    public double getWeight() { return weight; }
}
