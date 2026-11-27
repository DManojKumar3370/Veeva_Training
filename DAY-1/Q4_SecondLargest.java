import java.util.Scanner;

public class Q04_SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long largest = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num > largest) {
                second = largest;
                largest = num;
            } else if (num < largest && num > second) {
                second = num;
            }
        }
        if (second == Long.MIN_VALUE) {
            System.out.println("None");
        } else {
            System.out.println(second);
        }
    }
}
