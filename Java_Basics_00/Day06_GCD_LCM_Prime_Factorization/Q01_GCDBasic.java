package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Find GCD using basic iteration.
 * Example: 12, 18 -> 6
 * Explanation: Check all possible common divisors.
 * Algorithm: Iterate from 1 to the smaller number.
 * Time Complexity: O(min(a, b))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q01_GCDBasic {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int gcd = 1;

        for (int i = 1; i <= Math.min(a, b); i++) {

            if (a % i == 0 && b % i == 0) {
                gcd = i;
            }
        }

        System.out.println(gcd);

        sc.close();
    }
}