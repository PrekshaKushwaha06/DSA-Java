import java.util.Scanner;
public class Array3 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();
        int[] vals= new int[n];

        for (int i = 0; i < n; i++) {
            vals[i] = sc.nextInt();
        }
        int max = vals[0];
        int min = vals[0];

        for (int i=0; i<n;i++){

            max=Math.max(vals[i],max);
            min=Math.min(vals[i],min);

        }
        System.out.println("Maximum:" + max);
        System.out.println("Minimum:"+ min);

    }
}
