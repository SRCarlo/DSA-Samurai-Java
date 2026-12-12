package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Find the sum of digits.
 * Example: 1234 -> 10
 * Algorithm: Modulus and division
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q02_SumOfDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        // Handle negative numbers using their digits.
        // Long.MIN_VALUE is also handled safely.
        long sum = 0;

        while (number != 0) {

            // Extract last digit
            long digit = number % 10;

            // Add digit to sum
            sum += Math.abs(digit);

            // Remove last digit
            number = number / 10;
        }

        System.out.println("Sum : " + sum);

        sc.close();
    }
}
