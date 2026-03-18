import java.util.Scanner;

public class Puppy_and_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int D = sc.nextInt();
            int N = sc.nextInt();

            int ans = N;

            for (int i = 0; i < D; i++) {
                ans = ans * (ans + 1) / 2;
            }

            System.out.println(ans);
        }
    }
}
