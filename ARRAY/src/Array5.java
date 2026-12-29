import java.util.Arrays;
import java.util.Scanner;
public class Array5 {
    public static void main(String []args){
        Scanner sc= new Scanner(System.in); // input

        int n= sc.nextInt();// read
        int[] nums= new int[n];
        int k; //temp

        for(int i=0; i<n ;i++){
            nums[i]= sc.nextInt();
        }
        for(int i=0; i<n/2 ;i++){
            k=nums[i];
            nums[i]=nums[n-1-i];
            nums[n-1-i]=k;

        }
        System.out.println("Reverse array:" + Arrays.toString(nums));
        sc.close();
    }

}
