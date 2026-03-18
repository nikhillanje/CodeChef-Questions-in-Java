import java.util.Scanner;

public class GCD_and_LCM {
    // Function to find GCD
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
            int A = sc.nextInt();
            int B = sc.nextInt();

            int g = gcd(A, B);
            long lcm = (long) A * B / g;

            System.out.println(g + " " + lcm);
        }
    }
}
