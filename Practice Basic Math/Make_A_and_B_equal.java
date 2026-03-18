import java.util.Scanner;

public class Make_A_and_B_equal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();

            // remove all factors of 2 from A
            while (A % 2 == 0) {
                A /= 2;
            }

            // remove all factors of 2 from B
            while (B % 2 == 0) {
                B /= 2;
            }

            if (A == B)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
