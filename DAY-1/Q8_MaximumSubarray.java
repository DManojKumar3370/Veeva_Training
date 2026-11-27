import java.util.Scanner;

public class Q08_MaximumSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = sc.nextInt();
        long maxSum = sum;
        for (int i = 1; i < n; i++) {
            int num = sc.nextInt();
            if (sum < 0) {
                sum = num;
            } else {
                sum += num;
            }
            if (sum > maxSum) {
                maxSum = sum;
            }
        }
        System.out.println(maxSum);
    }
}
