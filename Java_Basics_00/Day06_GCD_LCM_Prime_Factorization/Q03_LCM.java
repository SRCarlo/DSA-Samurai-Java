package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;
/*
 * Problem: Find LCM of two numbers.
 * Example: 12, 18 -> 36
 * Explanation: LCM = (a / GCD) * b.
 * Algorithm: First calculate GCD, then calculate LCM.
 * Time Complexity: O(log(min(a, b)))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q03_LCM {

    public static long gcd(long a, long b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            long remainder = a % b;

            a = b;
            b = remainder;
        }

        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();

        if (a == 0 || b == 0) {

            System.out.println(0);

        } else {

            long gcd = gcd(a, b);

            long lcm = Math.abs((a / gcd) * b);

            System.out.println(lcm);
        }

        sc.close();
    }
}
