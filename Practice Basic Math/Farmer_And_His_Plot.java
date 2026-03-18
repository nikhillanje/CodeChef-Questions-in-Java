import java.util.Scanner;

public class Farmer_And_His_Plot {
    // GCD function
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int M = sc.nextInt();

            int g = gcd(N, M);

            int result = (N * M) / (g * g);

            System.out.println(result);
        }
    }
}
