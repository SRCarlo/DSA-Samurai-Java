package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Count prime factors with repetition.
 * Example: 60 -> 4
 * Explanation: Count every successful prime division.
 * Algorithm: Repeated division.
 * Time Complexity: O(sqrt(N))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q07_CountPrimeFactors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        int count = 0;

        for (long i = 2; i <= number / i; i++) {

            while (number % i == 0) {

                count++;

                number /= i;
            }
        }

        if (number > 1) {
            count++;
        }

        System.out.println(count);

        sc.close();
    }
}