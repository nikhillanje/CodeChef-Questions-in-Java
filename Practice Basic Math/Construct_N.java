import java.util.Scanner;

public class Construct_N {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();

            boolean possible = false;

            for (int y = 0; y * 7 <= N; y++) {
                int remaining = N - y * 7;

                if (remaining % 2 == 0) {
                    possible = true;
                    break;
                }
            }

            if (possible)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
