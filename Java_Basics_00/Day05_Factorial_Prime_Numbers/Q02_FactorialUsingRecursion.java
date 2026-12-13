package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Find factorial using recursion.
 * Example: 5 -> 120
 * Algorithm: Recursion
 * Time Complexity: O(N)
 * Space Complexity: O(N) recursion stack
 */

import java.util.Scanner;

public class Q02_FactorialUsingRecursion {

    static long fact(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * fact(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0) {

            System.out.println("Invalid Input.");

        } else if (n > 20) {

            System.out.println("Result exceeds long range.");

        } else {

            long result = fact(n);

            System.out.println("Factorial : " + result);
        }

        sc.close();

    }

}
