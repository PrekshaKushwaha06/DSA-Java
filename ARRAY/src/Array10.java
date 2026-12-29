import java.util.HashMap;
import java.util.Scanner;
public class Array10 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter Array size");
        int n= sc.nextInt();
        int[] arr= new int[n];

        for(int i=0; i<n;i++){
            arr[i]=sc.nextInt();
        }
        HashMap<Integer,Boolean> map= new HashMap<>();
        sc.close();

        for(int i=0;i<n;i++){
            if(!map.containsKey(arr[i])){
                System.out.print(arr[i]+" ");
                map.put(arr[i],false);;
            }
        }
        sc.close();

    }
}
