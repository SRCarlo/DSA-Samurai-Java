package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Find GCD of an array.
 * Example: [12, 18, 24, 30, 36] -> 6
 * Explanation: Calculate GCD successively.
 * Algorithm: Euclidean Algorithm.
 * Logic:
        GCD(12, 18) = 6
        GCD(6, 24) = 6
        GCD(6, 30) = 6
        GCD(6, 36) = 6
 * Time Complexity: O(N * log(M)), approximately.
 * Space Complexity: O(1), excluding input storage.
 */

import java.util.Scanner;

public class Q09_GCDOfArray {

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

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int result = 0;

        for (int i = 0; i < n; i++) {

            int number = sc.nextInt();

            result = gcd(result, number);
        }

        System.out.println(result);

        sc.close();
    }
}