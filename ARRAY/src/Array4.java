import java.util.Scanner;
public class Array4 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();
        int[] rollno= new int[n];
        for (int i=0; i<n ;i++){
            rollno[i]=sc.nextInt();
        }
        int num= sc.nextInt();
        int index=-1;
        for (int i=0; i<n ;i++){
            if (rollno[i]==num){
                index= i;
            } else {
                continue;
            }
        }
        System.out.println(index);;
        sc.close();



    }
}
