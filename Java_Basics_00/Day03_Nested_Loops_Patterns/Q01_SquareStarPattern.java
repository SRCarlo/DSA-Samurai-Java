package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print a square star pattern / Given N, print an N × N square using stars.
 * Example: N = 4
 *
 * Output:
 
        * * * *
        * * * *
        * * * *
        * * * *
 
 * Algorithm: Nested loops
 * Logic: - Outer loop runs N times.
          - Inner loop runs N times for every row.
          - Print a star in every column.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q01_SquareStarPattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();

    }
}
