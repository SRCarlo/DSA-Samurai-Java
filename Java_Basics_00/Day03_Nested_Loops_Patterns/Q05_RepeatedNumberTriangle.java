package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print the current row number repeatedly. / Print the row number repeatedly in each row.
 * Example: N = 5
 * Output:
 
        1
        2 2
        3 3 3
        4 4 4 4
        5 5 5 5 5

 * Algorithm: Nested loops
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q05_RepeatedNumberTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print(i + " ");
            }

            System.out.println();
        }

        sc.close();
    }

}
