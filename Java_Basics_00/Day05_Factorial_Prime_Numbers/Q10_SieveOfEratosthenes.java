package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Print all primes up to N.
 * Example: N = 20
 * Output: 2 3 5 7 11 13 17 19
 * Algorithm: Sieve of Eratosthenes
 * Concept: Instead of checking each number separately, mark multiples of prime numbers as non-prime.
 * Time Complexity: O(N log log N)
 * Space Complexity: O(N)
 */

import java.util.Scanner;
import java.util.Arrays;

public class Q10_SieveOfEratosthenes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("No prime numbers.");
            sc.close();
            return;
        }

        // Initially assume all numbers are prime
        boolean[] isPrime = new boolean[n + 1];

        Arrays.fill(isPrime, true);

        // 0 and 1 are not prime
        isPrime[0] = false;
        isPrime[1] = false;

        // Mark multiples of each prime as non-prime
        for (int i = 2; i <= n / i; i++) {

            if (isPrime[i]) {

                // Start from i * i
                for (int j = i * i; j <= n; j += i) {

                    isPrime[j] = false;
                }
            }
        }

        // Print all remaining prime numbers
        for (int i = 2; i <= n; i++) {

            if (isPrime[i]) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
