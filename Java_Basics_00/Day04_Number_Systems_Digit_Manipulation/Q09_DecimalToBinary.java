package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Convert decimal number to binary.
 * Example: 10 -> 1010
 * Algorithm: Repeated division by 2
 * Logic: Repeatedly divide the decimal number by 2 and store the remainders. Read the remainders in reverse order.
 * Time Complexity: O(log N)
 * Space Complexity: O(log N) for the StringBuilder
 */

import java.util.Scanner;

public class Q09_DecimalToBinary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Enter a non-negative number.");
        } else if (number == 0) {
            System.out.println("Binary = 0");
        } else {

            StringBuilder binary = new StringBuilder();

            while (number > 0) {

                // Find remainder after division by 2
                int remainder = number % 2;

                // Store the remainder
                binary.append(remainder);

                // Divide number by 2
                number = number / 2;
            }

            // Remainders were collected backwards
            System.out.println("Binary : " + binary.reverse());
        }

        sc.close();
    }
}
