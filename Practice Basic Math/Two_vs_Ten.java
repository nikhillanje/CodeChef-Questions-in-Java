import java.util.Scanner;

public class Two_vs_Ten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            long X = sc.nextLong();

            if (X == 0) {
                System.out.println(0);
                continue;
            }

            if (X % 10 == 0) {
                System.out.println(0);
                continue;
            }

            if (X % 5 != 0) {
                System.out.println(-1);
                continue;
            }

            int count = 0;

            while (X % 10 != 0) {
                X *= 2;
                count++;
            }

            System.out.println(count);
        }
    }
}
