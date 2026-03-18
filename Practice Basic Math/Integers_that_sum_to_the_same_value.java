import java.util.Scanner;

public class Integers_that_sum_to_the_same_value {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        if (N == 1)
            System.out.println(0);
        else
            System.out.println(N - 1);
    }
}
