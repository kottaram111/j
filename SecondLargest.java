import java.util.Scanner;

public class SecondLargest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int max = a[0];
        int countMax = 1;

        for (int i = 1; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
                countMax = 1;
            } else if (a[i] == max) {
                countMax++;
            }
        }

        int second;
        if (countMax > 1) {
            second = max;
        } else {
            second = a[0] == max ? a[1] : a[0];
            for (int i = 0; i < n; i++) {
                if (a[i] != max && a[i] > second) {
                    second = a[i];
                }
            }
        }

        System.out.println(second);
        sc.close();
    }
}
