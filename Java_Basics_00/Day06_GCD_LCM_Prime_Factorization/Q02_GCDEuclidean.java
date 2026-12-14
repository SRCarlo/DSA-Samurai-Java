package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Find GCD using Euclidean Algorithm.
 * Example: 48, 18 -> 6
 * Explanation: Replace (a, b) with (b, a % b).
 * Algorithm: Repeat until b becomes zero.
 * Time Complexity: O(log(min(a, b)))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q02_GCDEuclidean {

    public static int gcd(int a, int b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            int remainder = a % b;

            a = b;
            b = remainder;
        }

        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(gcd(a, b));

        sc.close();
    }
}
