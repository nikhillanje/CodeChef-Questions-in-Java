import java.util.Scanner;

public class Make_AP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int A = sc.nextInt();
            int C = sc.nextInt();

            if ((A + C) % 2 == 0)
                System.out.println((A + C) / 2);
            else
                System.out.println(-1);
        }
    }
}
