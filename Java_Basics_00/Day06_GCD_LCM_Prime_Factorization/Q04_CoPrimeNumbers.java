package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Check co-prime numbers.
 * Example: 8, 15 -> Co-prime
 * Explanation: Two numbers are co-prime if their GCD is 1.
 * Algorithm: Use Euclidean Algorithm.
 * Time Complexity: O(log(min(a, b)))
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q04_CoPrimeNumbers {

    public static int gcd(int a, int b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            int remainder = a % b;

            a = b;
            b = remainder;
        }

        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (gcd(a, b) == 1) {
            System.out.println("Co-prime.");
        } else {
            System.out.println("Not Co-prime.");
        }

        sc.close();
    }
}
