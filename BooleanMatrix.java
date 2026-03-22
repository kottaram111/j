import java.util.Scanner;

public class BooleanMatrix {
    static void BooleanMatrixProblem(int[][] a, int m, int n) {
        boolean[] row = new boolean[m];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (a[i][j] == 1)
                    row[i] = true;

        for (int i = 0; i < m; i++)
            if (row[i])
                for (int j = 0; j < n; j++)
                    a[i][j] = 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] a = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = sc.nextInt();

        BooleanMatrixProblem(a, m, n);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j]);
                if (j < n - 1)
                    System.out.print(" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
