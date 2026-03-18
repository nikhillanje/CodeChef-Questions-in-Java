import java.util.*;

public class Count_max_Subarray {
    // count subarrays where max <= X
    public static int count(int[] arr, int X) {
        int cnt = 0;
        int len = 0;

        for (int x : arr) {
            if (x <= X) {
                len++;
                cnt += len;
            } else {
                len = 0;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int ans = count(arr, k) - count(arr, k - 1);

        System.out.println(ans);
    }
}
