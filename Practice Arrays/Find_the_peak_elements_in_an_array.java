import java.util.*;

public class Find_the_peak_elements_in_an_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean found = false;

        // Case 1: single element
        if (n == 1) {
            System.out.println(arr[0]);
            return;
        }

        // Check first element
        if (arr[0] > arr[1]) {
            System.out.print(arr[0] + " ");
            found = true;
        }

        // Check middle elements
        for (int i = 1; i < n - 1; i++) {
            if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
                System.out.print(arr[i] + " ");
                found = true;
            }
        }

        // Check last element
        if (arr[n - 1] > arr[n - 2]) {
            System.out.print(arr[n - 1] + " ");
            found = true;
        }

        // If no peak
        if (!found) {
            System.out.print(-1);
        }
    }
}
