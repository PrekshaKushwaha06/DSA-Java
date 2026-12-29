
import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        String res = "";

        for (int i = 0; i < (str.length() + 1) / 2; i++) {
            res = res + str.charAt(i);

            if (i != str.length() - 1 - i) {
                res = res + str.charAt(str.length() - 1 - i);
            }
        }

        System.out.println(res);
        sc.close();
    }
}
