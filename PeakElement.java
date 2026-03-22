import java.util.Scanner;

public class PeakElement {

        // TODO: Read n
        // TODO: Read the array elements
        // TODO: Find the first peak element and print its index
        public static void main(String args[]) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                        arr[i] = sc.nextInt();
                }
                if (n == 1) {
                        System.out.println(0);
                } else if (arr[0] > arr[1]) {
                        System.out.println(0);
                } else {
                        for (int i = 1; i < n - 1; i++) {
                                if (arr[i] > arr[i + 1] && arr[i] > arr[i - 1]) {
                                        System.out.println(i);
                                        return;
                                }
                        }
                        if (arr[n - 1] > arr[n - 2]) {
                                System.out.println(n - 1);
                        } else {
                                System.out.println(-1);
                        }

                }
        }
}
