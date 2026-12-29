
import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] marks = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        double average = (double) total / n;

        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", average);

        sc.close();
    }
}


