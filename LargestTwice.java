import java.util.Scanner;

public class LargestTwice {

        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                int n = sc.nextInt();

                int[] nums = new int[n];

                for (int i = 0; i < n; i++) {
                        nums[i] = sc.nextInt();
                }

                int max = nums[0];
                int maxIndex = 0;

                for (int i = 1; i < n; i++) {
                        if (nums[i] > max) {
                                max = nums[i];
                                maxIndex = i;
                        }
                }

                boolean isValid = true;
                for (int i = 0; i < n; i++) {
                        if (i != maxIndex && max < 2 * nums[i]) {
                                isValid = false;
                                break;
                        }
                }

                if (isValid) {
                        System.out.println(maxIndex);
                } else {
                        System.out.println(-1);
                }

                sc.close();
        }
}
