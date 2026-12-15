package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Find factorial using a loop.
 * Example: 5 -> 120
 * Explanation: Multiply all integers from 1 to N.
 * Algorithm: Iteration.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q08_Factorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Enter a number from 0 to 20");
            sc.close();
            return;
        }

        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        System.out.println(factorial);

        sc.close();
    }
}
