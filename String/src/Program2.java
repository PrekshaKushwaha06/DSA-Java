//SHEET QUES 1
import java.util.Scanner;
public class Program2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); // input le lenge user se
        String sentence = sc.nextLine(); // input hua hua value ko read karenge
        String[] words = sentence.split(" ");
        String finalResult = "";
        for(int i=0; i< words.length; i++){
            String word = words[i];
            String result = ""; //
            int left = 0;
            int right = word.length() - 1;
            while(left<right) {
                char first = word.charAt(left);
                char last = word.charAt(right);
                int positionStart = first - 'A' + 1;
                int positionEnd = last- 'A' + 1;
                int value = Math.abs(positionStart - positionEnd);
                result += value;
                left++;
                right--;
            }
            if( left == right){
                char middle = word.charAt(left);
                int position = middle - 'A' + 1;
                result+= position;
            }
            finalResult += result;
        }
        System.out.println(finalResult);
    }
}