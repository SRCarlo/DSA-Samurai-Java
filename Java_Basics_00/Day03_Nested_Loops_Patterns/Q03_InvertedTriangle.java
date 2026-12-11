package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print an inverted right-angle triangle./ Print a triangle whose number of stars decreases in every row.
 * Example: N = 5
 * Output:

        * * * * *
        * * * *
        * * *
        * *
        *
        
 * Algorithm: Nested loops
 * Logic: Start with N stars and reduce the number by one in every row.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q03_InvertedTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {

                System.out.print("* ");
            }

            System.out.println();
        }
        sc.close();
    }

}
