// Chef and Chocolates
// Chef has X 5 rupee coins and Y 10 rupee coins. Chef goes to a shop to buy chocolate 
// for Chefina where each chocolate costs Z rupees. Find the maximum number of chocolates that 
// Chef can buy for Chefina.

// Input Format
// The first line contains a single integer T — the number of test cases. Then the test cases follow.
// The first and only line of each test case contains three integers X, Y and Z — the number of 5 rupee coins, 
// the number of 10 rupee coins and the cost of each chocolate.

// Output Format
// For each test case, output the maximum number of chocolates that Chef can buy for Chefina.

// 4 (Test Case)
// 10 10 10----->15
// 3 1 8-------->3
// 8 1 3-------->16
// 4 4 1000------>0

import java.util.Scanner;

public class Chef_and_Chocolates {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            int z = scanner.nextInt();
            // Your code goes here

            int totalMoney = (5 * x) + (10 * y);

            System.out.println(totalMoney / z);

        }

    }

}
