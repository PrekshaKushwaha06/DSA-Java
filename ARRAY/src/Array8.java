
import java.util.Scanner;

public class Array8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt(); //2  1 2 3
        int c = sc.nextInt(); //3  4 5 6

        int[][] A = new int[r][c];

        for (int i = 0; i < r; i++) {  //0 1
            for (int j = 0; j < c; j++) { // 1 2 3  (00,01,02, 10,11,12)
                A[i][j] = sc.nextInt();
            }
        }

        for (int j = 0; j < c; j++) { // 3  0 1 2
            for (int i = 0; i < r; i++) { //2  0 1
                System.out.print(A[i][j] + " ");  // 00,01,  10,11,   20,21
            }
            System.out.println();
        }

        sc.close();
    }
}
