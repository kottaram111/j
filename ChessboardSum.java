import java.util.Scanner;

public class ChessboardSum {
        public static void main(String args[]) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int[][] chbrd = new int[n][n];
                for (int i = 0; i < n; i++) {
                        for (int j = 0; j < n; j++) {
                                chbrd[i][j] = sc.nextInt();
                        }
                }
                int sumwht = 0, sumblk = 0;
                for (int i = 0; i < n; i++) {
                        for (int j = 0; j < n; j++) {
                                if ((i + j) % 2 == 0) {
                                        sumwht += chbrd[i][j];
                                } else {
                                        sumblk += chbrd[i][j];
                                }
                        }
                }
                System.out.print(sumwht + "\n" + sumblk);

                sc.close();
        }

}
