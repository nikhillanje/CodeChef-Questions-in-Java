
import java.util.*;

public class MIN_To_MAX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Step 1: find minimum
            int min = arr[0];
            for (int i = 1; i < n; i++) {
                if (arr[i] < min) {
                    min = arr[i];
                }
            }

            // Step 2: count elements not equal to min
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (arr[i] != min) {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}
