package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

/*
 * Problem: Count digits in an integer.
 * Example: 12345 -> 5
 * Algorithm: Repeated division by 10
 * Time Complexity: O(D), where D is the number of digits.
 * Space Complexity: O(1)
 */

public class Q07_CountDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        // Convert to positive magnitude safely,
        // including Long.MIN_VALUE.
        long value = Math.abs(number);

        int count = 0;

        // Zero has exactly one digit.
        if (value == 0) {
            count = 1;
        } else {

            while (value > 0) {

                // Remove the last digit
                value = value / 10;

                count++;
            }
        }

        System.out.println("Digits = " + count);

        sc.close();
    }
}
