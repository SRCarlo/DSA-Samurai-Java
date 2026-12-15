package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Count digits in a number.
 * Example: 58329 -> 5
 * Explanation: Each division by 10 removes the last digit.
 * Algorithm: Digit extraction using a loop.
 * Time Complexity: O(D), where D is the number of digits.
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q04_CountDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        number = Math.abs(number);

        int count = 0;

        if (number == 0) {
            count = 1;
        } else {

            while (number > 0) {
                count++;
                number /= 10;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
