package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Calculate product of digits.
 * Example: 234 -> 24
 * Algorithm: Modulus and division
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q05_ProductOfDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        long product = 1;

        // Zero has a digit product of zero
        if (number == 0) {
            product = 0;
        }

        while (number != 0) {

            // Extract digit
            long digit = Math.abs(number % 10);

            // Multiply digit
            product = product * digit;

            // Remove last digit
            number = number / 10;
        }

        System.out.println("Product : " + product);

        sc.close();
    }
}
