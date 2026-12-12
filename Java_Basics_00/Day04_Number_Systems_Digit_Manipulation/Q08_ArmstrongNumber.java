package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Check Armstrong number.
 * Example: 153 -> Armstrong
 * Algorithm: Digit extraction and exponentiation
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q08_ArmstrongNumber {

    // Calculate digit raised to the given power
    static long power(int digit, int exponent) {

        long result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= digit;
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        if (number < 0) {
            System.out.println("Not Armstrong");
            sc.close();
            return;
        }

        long original = number;
        long temp = number;

        int digits = 0;

        // Count digits
        do {
            digits++;
            temp = temp / 10;
        } while (temp != 0);

        temp = number;

        long sum = 0;

        // Calculate sum of powered digits
        do {
            int digit = (int) (temp % 10);

            sum += power(digit, digits);

            temp = temp / 10;

        } while (temp != 0);

        if (sum == original) {
            System.out.println("Armstrong.");
        } else {
            System.out.println("Not Armstrong.");
        }

        sc.close();
    }
}
