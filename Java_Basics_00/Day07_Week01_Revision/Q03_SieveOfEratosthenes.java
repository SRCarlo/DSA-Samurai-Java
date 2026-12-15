package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Find all prime numbers up to N.
 * Example: N = 20 -> 2 3 5 7 11 13 17 19
 * Explanation: Mark multiples of every prime as composite.
 * Algorithm: Sieve of Eratosthenes.
 * Time Complexity: O(N log log N)
 * Space Complexity: O(N)
 */

import java.util.Scanner;

public class Q03_SieveOfEratosthenes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("No prime numbers");
            sc.close();
            return;
        }

        boolean[] isPrime = new boolean[n + 1];

        // Initially, assume every number is prime.
        for (int i = 2; i <= n; i++) {
            isPrime[i] = true;
        }

        // Eliminate multiples of prime numbers.
        for (int i = 2; i <= n / i; i++) {

            if (isPrime[i]) {

                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Print remaining prime numbers.
        for (int i = 2; i <= n; i++) {

            if (isPrime[i]) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}