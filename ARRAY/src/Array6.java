import java.util.Scanner;
public class Array6 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n =sc.nextInt();
        int[] a= new int[n];
        int pos=0;
        int neg=0;
        int zero=0;
        for (int i=0; i<n ; i++){
            a[i]=sc.nextInt();
        }
        for (int i=0; i<n ;i++){
            if(a[i]==0){
                zero+=1;
            } else if (a[i]>0) {
                pos += 1;
            }else {
                neg += 1;
            }
        }
        System.out.println("Positive"+ pos);
        System.out.println("Negative"+ neg);
        System.out.println("Zero"+ zero);
        sc.close();
    }


}

