package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;

/*
 * Problem: Check Armstrong Number.
 * Example: 153 -> Armstrong Number
 * Explanation: 1^3 + 5^3 + 3^3 = 153.
 * Algorithm: Extract digits and calculate their powers.
 * Time Complexity: O(D^2) with repeated multiplication.
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q05_ArmstrongNumber {

    public static long power(int base, int exponent) {

        long result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= base;
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Not Armstrong Number.");
            sc.close();
            return;
        }

        int original = number;

        int digits = String.valueOf(number).length();

        long sum = 0;

        while (number > 0) {

            int digit = number % 10;

            sum += power(digit, digits);

            number /= 10;
        }

        if (sum == original) {
            System.out.println("Armstrong Number.");
        } else {
            System.out.println("Not Armstrong Number.");
        }

        sc.close();
    }
}