package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print a hollow square.
 * Example: N = 5
 * Output:
 
            * * * * *
            *       *
            *       *
            *       *
            * * * * *
            
 * Algorithm: Boundary condition using nested loops
 * Logic: Print a star if the current position is on the first row, last row, first column or last column. Otherwise print spaces.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */
import java.util.Scanner;

public class Q09_HollowSquare {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                // Check whether the current position is on boundary
                if (i == 1 || i == n || j == 1 || j == n) {

                    System.out.print("* ");
                } else {

                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}
