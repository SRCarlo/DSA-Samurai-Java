package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print a centered pyramid.
 * Example: N = 4
 * Output:
 
                  *
                * * *
              * * * * *
            * * * * * * *
        
 * Algorithm: Nested loops for spaces and stars
 * Logic: 
        Every row has two parts:
            1. Spaces before the stars.
            2. Stars in the middle.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q06_PyramidPattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            // First: print leading spaces
            for (int j = 1; j <= n - i; j++) {

                System.out.print("  ");
            }

            // Second: print stars
            for (int j = 1; j <= 2 * i - 1; j++) {

                System.out.print("* ");
            }

            // Move to next row
            System.out.println();
        }

        sc.close();
    }
}
