import java.util.Scanner;

public class Balls_and_Boxes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            long N = sc.nextLong();
            long K = sc.nextLong();

            long minSum = K * (K + 1) / 2;

            if (N >= minSum)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
