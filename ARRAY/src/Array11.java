import java.util.Scanner;
public class Array11 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter Array size");
        int n= sc.nextInt();
        int[] arr= new int[n]; //0 0 0 0
       // int[] result=new int[n]; //0 0 0 0
        for(int i=0; i<n;i++){
            arr[i]=sc.nextInt(); // 0 1 4 0
        }                        // 0 0 0 0
        int j=0; // for result array index

        for(int i=0;i<arr.length;i++){
            /*if(arr[i]!=0){
                result[j]=arr[i];
                j++;
            }*/

            if(arr[i]!=0){
                arr[j]=arr[i];
                j++;// in place change
            }
        }
        //remaining length of j
        while(j<arr.length){
            arr[j]=0;
            j++;
        }
        /*for(int i=0;i< result.length;i++){
            System.out.print( result[i] +" ");
        }*/
        for(int i=0;i< arr.length;i++){
            System.out.print( arr[i] +" ");
        }

        sc.close();

    }
}
