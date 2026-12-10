package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

/*
 * Problem: Find the sum of digits of a number.
 * Example: 1234 -> 10
 * Algorithm: Modulus and division
 * Time Complexity: O(D), where D is the number of digits.
 * Space Complexity: O(1)
 */

public class Q08_SumOfDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        // Handle negative values, including Long.MIN_VALUE
        long value = Math.abs(number);

        long sum = 0;

        while (value > 0) {

            // Extract the last digit
            long digit = value % 10;

            // Add it to sum
            sum = sum + digit;

            // Remove the last digit
            value = value / 10;
        }

        System.out.println("Sum = " + sum);

        sc.close();
    }
}
