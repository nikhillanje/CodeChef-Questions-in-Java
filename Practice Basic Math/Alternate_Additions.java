import java.util.Scanner;

public class Alternate_Additions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            long A = sc.nextLong();
            long B = sc.nextLong();

            long D = B - A;

            if (D % 2 == 1 || D % 4 == 0)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
