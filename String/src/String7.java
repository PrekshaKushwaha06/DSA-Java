import java.util.Scanner;

public class String7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();// sentence input
        String[] words = sentence.split(" ");  //word split "ABA" "CAT"

        String finalResult = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toUpperCase();
            String result = "";

            if (word.length() == 1) {
                result += word.charAt(0) - 'A' + 1;
            } else {
                for (int j = 0; j < word.length() - 1; j++) {
                    char first = word.charAt(j);
                    char second = word.charAt(j + 1);

                    int positionStart = first - 'A' + 1;
                    int positionEnd = second - 'A' + 1;

                    int value = Math.abs(positionStart - positionEnd);

                    if (value != 0) {
                        result += value;
                    } else {
                        result += positionStart + positionEnd;
                    }
                }
            }

            finalResult += result;
        }

        System.out.println(finalResult);
        sc.close();
    }
}
