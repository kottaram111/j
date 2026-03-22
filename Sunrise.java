import java.util.Scanner;

public class Sunrise {

        public static void main(String args[]) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                        arr[i] = sc.nextInt();
                }
                int top = arr[0], count = 1;
                for (int i = 1; i < n; i++) {
                        if (arr[i] > top) {
                                top = arr[i];
                                count += 1;
                        }
                }
                System.out.println(count);
                sc.close();
        }
}
