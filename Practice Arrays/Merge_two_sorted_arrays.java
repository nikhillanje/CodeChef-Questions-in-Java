import java.util.*;

public class Merge_two_sorted_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] A = new int[n];
        int[] B = new int[m];

        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }

        for (int i = 0; i < m; i++) {
            B[i] = sc.nextInt();
        }

        int i = 0, j = 0;

        ArrayList<Integer> result = new ArrayList<>();

        // Merge process
        while (i < n && j < m) {
            if (A[i] <= B[j]) {
                result.add(A[i]);
                i++;
            } else {
                result.add(B[j]);
                j++;
            }
        }

        // Remaining elements
        while (i < n) {
            result.add(A[i]);
            i++;
        }

        while (j < m) {
            result.add(B[j]);
            j++;
        }

        // Print result
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
