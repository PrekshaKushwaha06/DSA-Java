import java.util.Scanner;
public class Array12 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter Array 1 size");
        int n= sc.nextInt();
        int[] arr1= new int[n];
        for(int i=0; i<n;i++) {
            arr1[i] = sc.nextInt();

        }

        System.out.print("enter Array 2 size");
        int m= sc.nextInt();
        int[] arr2= new int[m];
        for(int j=0; j<m;j++){
            arr2[j]=sc.nextInt();
        }

        int[] result=new int[n+m];
        int i=0;
        int j=0;
        int k=0;

        while(i<n && j<m){
            if(arr1[i]<= arr2[j]){
                result[k]=arr1[i];
                i++;
            }
            else{
                result[k]=arr2[j];
                j++;
            }

            k++;
        }
        while(i<n){
            result[k]=arr1[i];
            i++;
            k++;
        }

        while(j<m){
            result[k]=arr2[j];
            j++;
            k++;
        }
        for (int x=0; x<result.length; x++){
            System.out.print(result[x] + " ");
        }
        sc.close();

    }
}
