import java.util.Scanner;

public class CheckPrime {

        // TODO: Read n
        // TODO: Check if n is prime
        // Hint:
        // 1. If n <= 1, it is Not Prime.
        // 2. Loop from 2 to sqrt(n). If n is divisible by any number, it is Not Prime.
        // 3. Otherwise, it is Prime.
        // TODO: Print "Prime" or "Not Prime"
        public static void ch(int n) {
                if (n < 2) {
                        System.out.println("Not Prime");
                        return;
                }
                for (int i = 2; i <= n / 2; i++) {
                        if (n % i == 0) {
                                System.out.println("Not Prime");
                                return;
                        }
                }
                System.out.println("Prime");
        }

        public static void main(String args[]) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                ch(n);
                sc.close();

        }

}
