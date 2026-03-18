import java.util.Scanner;

public class Test_Averages {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            if (A + B >= 70 && A + C >= 70 && B + C >= 70)
                System.out.println("PASS");
            else
                System.out.println("FAIL");
        }
    }
}
