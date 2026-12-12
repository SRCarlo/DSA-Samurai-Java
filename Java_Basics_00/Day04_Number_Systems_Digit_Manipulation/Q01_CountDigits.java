package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Count the digits in an integer.
 * Example: 12345 -> 5
 * Algorithm: Repeated division by 10
 * Logic:
        1. Convert the number to its non-negative magnitude.
        2. Keep dividing it by 10.
        3. Increase the counter after every division.
        4. Handle zero separately.
 * Time Complexity: O(D), D = number of digits
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q01_CountDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        // Handle zero separately
        if (number == 0) {
            System.out.println(1);
        } else {

            // Convert number into a positive magnitude safely.
            // This also handles Long.MIN_VALUE.
            int count = 0;

            do {
                number = number / 10;
                count++;

            } while (number != 0);

            System.out.println("Digits : " + count);
        }

        sc.close();
    }
}
