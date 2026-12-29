import java.util.Scanner;
public class Array7 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
         int r= sc.nextInt();
         int c= sc.nextInt();
         int[] [] A= new int[r] [c];
         int[] [] B= new int[r] [c];
         int[] [] sum=new int[r] [c];
         //input for A
        for(int i=0; i<r ; i++){
            for (int j=0; j<c ;j++){
                A[i][j]=sc.nextInt();
            }
        }
        //input for B
        for(int i=0; i<r ; i++){
            for (int j=0; j<c ;j++){
                B[i][j]=sc.nextInt();
            }
        }

        //sum
        for(int i=0; i<r ; i++){
            for (int j=0; j<c ;j++){
                sum[i][j]=A[i][j]+B[i][j];
            }
        }

        // Print the resulting matrix
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();

    }
}
