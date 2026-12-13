package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Print prime numbers from 1 to N.
 * Example: N = 20
 * Algorithm: Repeated optimized prime checks
 * Time Complexity: O(N * sqrt(N)) upper bound
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q05_PrimesInRange {

    static boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= n / i; i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 2; i <= n; i++) {

            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
