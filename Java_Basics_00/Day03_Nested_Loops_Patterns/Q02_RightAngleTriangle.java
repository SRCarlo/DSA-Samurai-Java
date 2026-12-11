package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print a right-angle triangle. / Print a triangle where each row contains as many stars as its row number.
 * Example: N = 5
 * Output:
 
        *
        * *
        * * *
        * * * *
        * * * * *
        
 * Algorithm: Nested loops
 * Logic: The outer loop controls rows. The inner loop prints stars from 1 to the current row.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q02_RightAngleTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }

}
