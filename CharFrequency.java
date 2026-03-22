import java.util.Scanner;

public class CharFrequency {

        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                String word = sc.nextLine();
                char ch = sc.next().charAt(0);
                int c = 0;
                for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == ch) {
                                c++;
                        }
                }
                sc.close();
                System.out.println(c);
        }
}
