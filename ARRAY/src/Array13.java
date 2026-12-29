import java.util.Scanner;
public class Array13 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n for r and c of the matrix:");
        int n= sc.nextInt();
        int[][] mat=new int[n][n];;
        for (int i=0; i<n ;i++){
            for (int j=0;j<n; j++){
                mat[i][j]=sc.nextInt();
            }
        }
        int sumMain=0;
        int sumSec=0;


        for (int i=0; i<n;i++){
            for(int j=0; j<n; j++){
                if(i==j){
                    sumMain+=mat[i][j];
                }
                if(i+j==n-1){
                    sumSec+=mat[i][j];

                }
            }
        }
        System.out.println("main diagonal sum:" + sumMain);
        System.out.println("sec diagonal sum:" + sumSec);
        System.out.println("diff " + (sumMain-sumSec));
        sc.close();
    }
}
