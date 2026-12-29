
import java.util.Scanner;

public class Array9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter array size:");
        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }

        if (n <= 1) {
            System.out.println(-1);
            sc.close();
            return;
        }

        int max = nums[0];
        Integer secondMax = null;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                secondMax = max;
                max = nums[i];
            }
            else if (nums[i] < max &&
                    (secondMax == null || nums[i] > secondMax)) {
                secondMax = nums[i];
            }
        }

        if (secondMax == null) {
            System.out.println(-1);
        } else {
            System.out.println("Second largest: " + secondMax);
        }

        sc.close();
    }
}
