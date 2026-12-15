package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Print Fibonacci Series.
 * Example: n = 7 -> 0 1 1 2 3 5 8
 * Explanation: Every number is the sum of the previous two.
 * Algorithm: Iterative approach.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q01_FibonacciSeries {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long first = 0;
        long second = 1;

        for (int i = 0; i < n; i++) {

            System.out.print(first + " ");

            long next = first + second;

            first = second;
            second = next;
        }

        sc.close();
    }
}