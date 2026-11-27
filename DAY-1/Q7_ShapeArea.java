import java.util.Scanner;

public class Q07_ShapeArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        double area;
        switch (choice) {
            case 1:
                double radius = sc.nextDouble();
                area = 3.14 * radius * radius;
                break;
            case 2:
                double length = sc.nextDouble();
                double width = sc.nextDouble();
                area = length * width;
                break;
            case 3:
                double base = sc.nextDouble();
                double height = sc.nextDouble();
                area = 0.5 * base * height;
                break;
            default:
                System.out.println("Invalid Choice");
                return;
        }
        System.out.printf(java.util.Locale.US, "%.2f%n", area);
    }
}
