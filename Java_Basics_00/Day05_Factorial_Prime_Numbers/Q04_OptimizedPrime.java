package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Optimized prime number check.
 * Example: 97 -> Prime
 * Algorithm: Trial division up to square root
 * Time Complexity: O(sqrt(N))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q04_OptimizedPrime {

    static boolean isPrime(int n) {

        // Prime numbers must be greater than 1
        if (n < 2) {
            return false;
        }

        // 2 is prime
        if (n == 2) {
            return true;
        }

        // Other even numbers are not prime
        if (n % 2 == 0) {
            return false;
        }

        // Check only odd divisors
        for (int i = 3; i <= n / i; i += 2) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (isPrime(n)) {
            System.out.println("Prime.");
        } else {
            System.out.println("Not Prime.");
        }

        sc.close();
    }
}
