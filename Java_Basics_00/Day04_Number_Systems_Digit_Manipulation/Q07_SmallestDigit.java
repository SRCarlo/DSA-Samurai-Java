package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Find the smallest digit.
 * Example: 58324 -> 2
 * Algorithm: Digit extraction and comparison
 * Time Complexity: O(D)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q07_SmallestDigit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();

        if (number == 0) {

            System.out.println("Smallest digit : 0");

        } else {

            int smallest = 9;

            while (number != 0) {

                int digit = (int) Math.abs(number % 10);

                if (digit < smallest) {
                    smallest = digit;
                }

                number = number / 10;
            }

            System.out.println("Smallest digit : " + smallest);
        }

        sc.close();
    }
}
