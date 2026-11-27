import java.util.Scanner;

public class Q10_EquilibriumIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        long rightSum = 0;
        long leftSum = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            rightSum += arr[i];
        }
        int index = -1;
        for (int i = 0; i < n; i++) {
            rightSum -= arr[i];
            if (leftSum == rightSum) {
                index = i;
                break;
            }
            leftSum += arr[i];
        }
        System.out.println(index);
    }
}
