import java.util.Scanner;

public class SumExceptSelf {
        public static void main(String args[]) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                        arr[i] = sc.nextInt();
                }
                int sum = 0;
                for (int i = 0; i < n; i++) {
                        sum += arr[i];
                }
                for (int i = 0; i < n; i++) {
                        System.out.print(sum - arr[i]);
                        if (i < n - 1) {
                                System.out.print(" ");
                        }
                }
        }
}
