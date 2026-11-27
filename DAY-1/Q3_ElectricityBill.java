import java.util.Scanner;

public class Q03_ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int units = sc.nextInt();
        double bill = 50;
        if (units <= 100) {
            bill += units * 1.5;
        } else if (units <= 200) {
            bill += 150 + (units - 100) * 2.5;
        } else {
            bill += 150 + 250 + (units - 200) * 4;
        }
        System.out.printf(java.util.Locale.US, "%.2f%n", bill);
    }
}
