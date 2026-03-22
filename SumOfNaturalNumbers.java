import java.util.Scanner;

public class SumOfNaturalNumbers {

    // TODO: Create the method public static int NumberSum(int n)
    // It should calculate and return the sum of first n natural numbers

    // Inside main method
    // TODO: Read N using Scanner
    // TODO: Call NumberSum(N)
    // TODO: Print the result
    public static int NumberSum(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        System.out.println(NumberSum(N));
        sc.close();
    }
}
