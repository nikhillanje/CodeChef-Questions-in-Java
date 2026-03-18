import java.util.*;

public class Add_One {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String num = sc.next();

            StringBuilder sb = new StringBuilder(num);

            int i = sb.length() - 1;

            // process from last digit
            while (i >= 0) {
                if (sb.charAt(i) == '9') {
                    sb.setCharAt(i, '0');
                    i--;
                } else {
                    sb.setCharAt(i, (char) (sb.charAt(i) + 1));
                    break;
                }
            }

            // if all digits were 9
            if (i < 0) {
                sb.insert(0, '1');
            }

            System.out.println(sb.toString());
        }
    }
}
