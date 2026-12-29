import java.util.Scanner;
public class Array14 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter row");
        int r=sc.nextInt();
        System.out.print("enter column");
        int c=sc.nextInt();
        int[][] mat= new int[r][c];

        for(int i=0;i<r;i++){
            for(int j=0; j<c ;j++){
                mat[i][j]=sc.nextInt();
            }
        }

        //sum of rows 00 01 02 03, 10 11 12 13

        for(int i=0;i<r ;i++){
            int rowSum=0;
            for(int j=0 ;j<c;j++){
                rowSum+=mat[i][j];

            }
            System.out.println("row"+ i + "sum" + rowSum);

        }
        // column sum c1=00 10 20 30, 01 11 21 31

        for(int i=0; i<c ;i++){
            int sumC=0;
            for(int j=0;j<r ;j++){
                sumC+=mat[j][i];
            }
            System.out.println("column"+ i + "sum" + sumC);

        }


        sc.close();
    }
}
