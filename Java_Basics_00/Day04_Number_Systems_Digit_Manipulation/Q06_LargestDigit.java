package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Find the largest digit.
 * Example: 58324 -> 8
 * Algorithm: Digit extraction and comparison
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q06_LargestDigit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        // Handle the zero input
        if (number == 0) {

            System.out.println("Largest digit : 0");

        } else {

            int largest = 0;

            while (number != 0) {

                // Extract absolute last digit
                int digit = (int) Math.abs(number % 10);

                // Update largest digit
                if (digit > largest) {
                    largest = digit;
                }

                // Remove last digit
                number = number / 10;
            }

            System.out.println("Largest digit : " + largest);
        }

        sc.close();
    }
}
