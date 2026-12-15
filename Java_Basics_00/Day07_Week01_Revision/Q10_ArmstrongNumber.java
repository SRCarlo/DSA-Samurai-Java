package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Check Armstrong number.
 * Example: 153 -> Armstrong
 * Explanation: 1^3 + 5^3 + 3^3 = 153.
 * Algorithm: Extract digits and calculate powers.
 * Time Complexity: O(D^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q10_ArmstrongNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Not Armstrong");
            sc.close();
            return;
        }

        int original = number;

        int digits = String.valueOf(number).length();

        long sum = 0;

        while (number > 0) {

            int digit = number % 10;

            long power = 1;

            for (int i = 0; i < digits; i++) {
                power *= digit;
            }

            sum += power;

            number /= 10;
        }

        System.out.println(sum == original
                ? "Armstrong"
                : "Not Armstrong");

        sc.close();
    }
}