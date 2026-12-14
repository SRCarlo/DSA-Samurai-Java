package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Find largest prime factor.
 * Example: 60 -> 5
 * Explanation: The last remaining prime factor is the largest.
 * Algorithm: Repeated division.
 * Time Complexity: O(sqrt(N))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q08_LargestPrimeFactor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        if (number < 2) {
            System.out.println("No prime factor.");
            sc.close();
            return;
        }

        long largest = -1;

        for (long i = 2; i <= number / i; i++) {

            while (number % i == 0) {

                largest = i;

                number /= i;
            }
        }

        if (number > 1) {
            largest = number;
        }

        System.out.println(largest);

        sc.close();
    }
}
