import java.util.Scanner;

public class Factorial {

    // TODO: Create a method 'public static long factorial(int n)'
    // It should return the factorial of n.

    // TODO: Read input n
    // TODO: Call factorial(n)
    // TODO: Print the result
    public static int factorial(int n) {
        int fac = 1;
        for (int i = 1; i <= n; i++) {
            fac *= i;
        }
        return fac;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(factorial(n));
        sc.close();
    }

}
