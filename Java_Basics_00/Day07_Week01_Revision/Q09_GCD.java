package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Find GCD of two numbers.
 * Example: 48, 18 -> 6
 * Explanation: Repeatedly use the remainder.
 * Algorithm: Euclidean Algorithm.
 * Time Complexity: O(log(min(a, b)))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q09_GCD {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            long remainder = a % b;

            a = b;
            b = remainder;
        }

        System.out.println(a);

        sc.close();
    }
}
