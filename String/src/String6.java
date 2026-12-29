
import java.util.Scanner;

public class String6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();
        String[] words = sentence.split(" ");

        String finalResult = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toUpperCase();

            int sum = 0;
            int distinct = 0;
            boolean[] seen = new boolean[26];

            for (int j = 0; j < word.length(); j++) {
                char alpha = word.charAt(j);// har word ke char ko
                int pos = alpha - 'A' + 1; // position liya

                sum += pos; //sum kiya

                int index = alpha - 'A';

                if (!seen[index]) {
                    distinct++;
                    seen[index] = true;
                }
            }

            int finalsum = sum * distinct;
            finalResult += finalsum;
        }

        System.out.println(finalResult);
        sc.close();
    }
}
