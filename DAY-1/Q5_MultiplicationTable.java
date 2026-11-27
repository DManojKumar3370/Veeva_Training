import java.util.Scanner;

public class Q05_MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        for (int i = 1; i <= k; i++) {
            System.out.println(n + " x " + i + " = " + ((long) n * i));
        }
    }
}
