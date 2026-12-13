package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Count positive factors.
 * Example: 12 -> 6
 * Algorithm: Divisibility check
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q07_CountFactors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if (num <= 0) {

            System.out.println("Enter a positive Integer.");

        } else {

            int count = 0;

            for (int i = 1; i <= num; i++) {

                if (num % i == 0) {
                    count++;
                }
            }

            System.out.println("Total Factors : " + count);
        }

        sc.close();
    }

}
