import java.util.Scanner;

public class program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();// sentence input
        String[] words = sentence.split(" "); //words break

        String finalResult = ""; //for final concat

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toUpperCase();
            String result = "";// temp store

            if (word.length() == 1) {
                result += word.charAt(0) - 'A' + 1; //char-65+1
            } else {
                for (int j = 0; j < word.length() - 1; j++) {
                    char first = word.charAt(j);
                    char second = word.charAt(j + 1);

                    int positionFirst = first - 'A' + 1;
                    int positionSecond = second - 'A' + 1;

                    int value = Math.abs(positionFirst - positionSecond);

                    result += value;
                }
            }

            finalResult += result;
        }

        System.out.println(finalResult);
        sc.close();
    }
}
