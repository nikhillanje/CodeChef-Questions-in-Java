import java.util.Scanner;

public class Divisible_by_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            long A = sc.nextLong();
            long B = sc.nextLong();

            if (A % 3 == 0 || B % 3 == 0)
                System.out.println(0);
            else if (Math.abs(A - B) % 3 == 0)
                System.out.println(1);
            else
                System.out.println(2);
        }
    }
}
