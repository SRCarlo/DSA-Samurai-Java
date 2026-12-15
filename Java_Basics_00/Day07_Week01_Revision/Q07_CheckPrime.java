package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Check whether a number is prime.
 * Example: 29 -> Prime
 * Explanation: Check divisibility up to the square root.
 * Algorithm: Optimized trial division.
 * Time Complexity: O(sqrt(N))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q07_CheckPrime {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        boolean isPrime = number >= 2;

        for (int i = 2; isPrime && i <= number / i; i++) {

            if (number % i == 0) {
                isPrime = false;
            }
        }

        System.out.println(isPrime ? "Prime" : "Not Prime");

        sc.close();
    }
}
