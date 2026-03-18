import java.util.Scanner;

public class Negative_Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            boolean hasPositive = (A > 0) || (B > 0) || (C > 0);
            boolean hasNegative = (A < 0) || (B < 0) || (C < 0);

            if (hasPositive && hasNegative)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
