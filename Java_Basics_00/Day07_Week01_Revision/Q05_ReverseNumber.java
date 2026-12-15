package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Reverse a number.
 * Example: 12345 -> 54321
 * Explanation: Extract digits and build the reverse.
 * Algorithm: Digit manipulation.
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q05_ReverseNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        long reverse = 0;

        while (number != 0) {

            long digit = number % 10;

            // Check before multiplying by 10.
            if (reverse > Long.MAX_VALUE / 10 ||
                    reverse < Long.MIN_VALUE / 10) {

                System.out.println("Overflow");
                sc.close();
                return;
            }

            reverse = reverse * 10 + digit;

            number /= 10;
        }

        System.out.println(reverse);

        sc.close();
    }
}