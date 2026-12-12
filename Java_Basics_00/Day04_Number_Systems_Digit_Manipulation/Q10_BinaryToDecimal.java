package Java_Basics_00.Day04_Number_Systems_Digit_Manipulation;

/*
 * Problem: Convert binary string to decimal.
 * Example: "1010" -> 10
 * Algorithm: Positional value calculation
 * Logic: Starting from the rightmost digit, multiply each binary digit by the corresponding power of 2 and add the results.
 * Time Complexity: O(B), B = number of binary digits
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q10_BinaryToDecimal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String binary = sc.next();

        long decimal = 0;

        boolean valid = true;

        for (int i = 0; i < binary.length(); i++) {

            char bit = binary.charAt(i);

            // Binary numbers can contain only 0 and 1
            if (bit != '0' && bit != '1') {
                valid = false;
                break;
            }

            // Check before multiplying by 2 and adding the bit
            int digit = bit - '0';

            if (decimal > (Long.MAX_VALUE - digit) / 2) {
                valid = false;
                break;
            }

            decimal = decimal * 2 + digit;
        }

        if (valid) {
            System.out.println("Decimal : " + decimal);
        } else {
            System.out.println("Invalid binary input or value too large.");
        }

        sc.close();
    }
}
