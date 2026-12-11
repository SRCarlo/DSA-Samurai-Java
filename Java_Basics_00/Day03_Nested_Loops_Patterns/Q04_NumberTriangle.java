package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print a number triangle. / Print numbers from 1 up to the row number in each row.
 * Example: N = 5
 * Output:
 
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5

 * Algorithm: Nested loops
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q04_NumberTriangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print(j + " ");
            }

            System.out.println();
        }

        sc.close();

    }

}
