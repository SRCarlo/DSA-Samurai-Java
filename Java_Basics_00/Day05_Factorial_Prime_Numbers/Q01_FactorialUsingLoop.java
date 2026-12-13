package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Find factorial using a loop.
 * Example: 5 -> 120
 * Algorithm: Iterative multiplication
 * Logic:
        1. Initialize factorial to 1.
        2. Multiply it by each number from 1 to N.
        3. Print the result.
        4. Handle negative input and overflow.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q01_FactorialUsingLoop {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0) {

            System.out.println("Invalid Input.");

        } else if (n > 20) {

            System.out.println("Result exceeds long range.");

        } else {

            long fact = 1;

            for (int i = 1; i <= n; i++) {

                fact = fact * i;
            }

            System.out.println("Factorial : " + fact);
        }

        sc.close();
    }

}
