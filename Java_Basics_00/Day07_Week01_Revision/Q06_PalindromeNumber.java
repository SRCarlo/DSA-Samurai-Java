package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Check palindrome number.
 * Example: 121 -> Palindrome
 * Explanation: Compare the original number with its reverse.
 * Algorithm: Digit manipulation.
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q06_PalindromeNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        if (number < 0) {
            System.out.println("Not Palindrome");
            sc.close();
            return;
        }

        long original = number;
        long reverse = 0;

        while (number > 0) {

            long digit = number % 10;

            reverse = reverse * 10 + digit;

            number /= 10;
        }

        if (original == reverse) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}
