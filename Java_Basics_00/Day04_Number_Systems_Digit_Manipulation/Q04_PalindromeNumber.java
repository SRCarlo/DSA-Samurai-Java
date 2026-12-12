package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Check whether a number is palindrome.
 * Example: 121 -> Palindrome
 * Algorithm: Reverse and compare
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q04_PalindromeNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        // Negative numbers are not palindromes here
        if (number < 0) {

            System.out.println("Not Palindrome.");

        } else {

            long original = number;
            long reverse = 0;

            while (number != 0) {

                long digit = number % 10;

                // Prevent overflow
                if (reverse > (Long.MAX_VALUE - digit) / 10) {
                    System.out.println("Not Palindrome.");
                    sc.close();
                    return;
                }

                reverse = reverse * 10 + digit;

                number = number / 10;
            }

            // Compare original and reversed values
            if (original == reverse) {
                System.out.println("Palindrome");
            } else {
                System.out.println("Not Palindrome");
            }
        }

        sc.close();
    }
}
