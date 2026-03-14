// Second Max of Three Numbers
// Problem Statement
// Write a program that accepts sets of three numbers, and 
// prints the second-maximum number among the three.

// Input
// First line contains the number of triples, N.
// The next N lines which follow each have three space separated integers.
// Output
// For each of the N triples, output one new line which contains the second-maximum integer among the three.

// 3  (Test Cases)
// 1 2 3------> 2
// 10 15 5-----> 10
// 100 999 500--> 500

import java.util.*;

public class Second_Max_of_Three_Numbers {
    public static void main(String[] args) {

        // your code goes here
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int i = 0; i < T; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            if ((a < b && a > c) || (a > b && a < c)) {
                System.out.println(a);
            }

            if ((b < a && b > c) || (b > a && b < c)) {
                System.out.println(b);
            }

            if ((c < b && c > a) || (c > b && c < a)) {
                System.out.println(c);
            }
        }

    }
}
