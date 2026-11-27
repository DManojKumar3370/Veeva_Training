import java.util.Scanner;

public class Q09_MethodOverloading {
    static int calculate(int a, int b) {
        return a + b;
    }

    static int calculate(int a, int b, int c) {
        return a + b + c;
    }

    static double calculate(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println(calculate(sc.nextInt(), sc.nextInt()));
                break;
            case 2:
                System.out.println(calculate(sc.nextInt(), sc.nextInt(), sc.nextInt()));
                break;
            case 3:
                System.out.println(calculate(sc.nextDouble(), sc.nextDouble()));
                break;
        }
    }
}
