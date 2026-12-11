package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print an inverted pyramid. / Print a centered pyramid upside down.
 * Example: N = 4
 * Output:
 
            * * * * * * *
              * * * * *
                * * *
                  *
                
 * Algorithm: Nested loops
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q07_InvertedPyramid {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {

                System.out.print("  ");
            }

            // Print decreasing odd number of stars
            for (int j = 1; j <= 2 * i - 1; j++) {

                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }
}
