import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        String[] arr = new String[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.next();
        }

        Arrays.sort(arr, new Comparator<String>() {
            public int compare(String a, String b) {
                return (b + a).compareTo(a + b);
            }
        });

        if (arr[0].equals("0")) {
            System.out.println("0");
            return;
        }

        String result = "";
        for (String s : arr) {
            result += s;
        }

        System.out.println(result);
        sc.close();
    }
}
