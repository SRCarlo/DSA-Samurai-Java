package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Check perfect number.
 * Example: 28 -> Perfect Number
 * Algorithm: Sum of proper divisors
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q09_PerfectNumber {

    static boolean isPerfect(int n) {

        if (n <= 1) {
            return false;
        }

        long sum = 1;

        // Check proper divisors, excluding n
        for (int i = 2; i <= n / i; i++) {

            if (n % i == 0) {

                sum += i;

                int pairedFactor = n / i;

                // Avoid counting the square root twice
                if (pairedFactor != i) {
                    sum += pairedFactor;
                }
            }
        }

        return sum == n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (isPerfect(n)) {
            System.out.println("Perfect Number.");
        } else {
            System.out.println("Not Perfect Number.");
        }

        sc.close();
    }
}
