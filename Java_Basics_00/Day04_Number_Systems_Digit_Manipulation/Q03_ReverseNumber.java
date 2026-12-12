package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Reverse the digits of an integer.
 * Example: 12345 -> 54321
 * Algorithm: Modulus and division
 * Logic:
        The formula is: reverse = reverse \times 10 + digit

     For every iteration:
        - Extract the last digit.
        - Add it to the reversed number.
        - Remove the last digit from the original number.

 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q03_ReverseNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        long reverse = 0;

        while (number != 0) {

            // Extract last digit
            long digit = number % 10;

            // Add digit to reversed number
            reverse = reverse * 10 + digit;

            // Remove last digit
            number = number / 10;
        }

        System.out.println("Reverse : " + reverse);

        sc.close();
    }
}
