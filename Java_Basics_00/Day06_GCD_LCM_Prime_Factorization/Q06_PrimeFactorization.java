package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Print prime factorization.
 * Example: 60 -> 2 2 3 5
 * Explanation: Divide the number by its smallest prime factors.
 * Algorithm: Repeated division.
 * Time Complexity: O(sqrt(N))
 * Space Complexity: O(1), excluding output.
 */

import java.util.Scanner;

public class Q06_PrimeFactorization {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        if (number < 2) {
            System.out.println("No prime factors.");
            sc.close();
            return;
        }

        for (long i = 2; i <= number / i; i++) {

            while (number % i == 0) {

                System.out.print(i + " ");

                number /= i;
            }
        }

        if (number > 1) {
            System.out.print(number);
        }

        System.out.println();

        sc.close();
    }
}