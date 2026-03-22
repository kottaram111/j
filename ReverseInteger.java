import java.util.Scanner;

public class ReverseInteger {
        // TODO: Read an integer and print its reverse
        private static int rev(int a) {
                int rev = 0;
                while (a > 0) {
                        rev = rev * 10 + a % 10;
                        a /= 10;
                }
                return rev;
        }

        public static void main(String args[]) {
                Scanner sc = new Scanner(System.in);
                int a = sc.nextInt();
                System.out.println(rev(a));
                sc.close();
        }
}
