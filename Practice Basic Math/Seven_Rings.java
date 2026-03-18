import java.util.Scanner;

public class Seven_Rings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int X = sc.nextInt();

            int total = N * X;

            if (total >= 10000 && total <= 99999)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
