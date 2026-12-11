package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print Floyd's triangle. / Print consecutive numbers in triangular form.
 * Example: N = 5
 * Output:
 
            1
            2 3
            4 5 6
            7 8 9 10
            11 12 13 14 15

 * Algorithm: Nested loops with a counter
 * Logic: Use a separate variable that increases after every printed number.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q08_FloydTriangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // Number to print
        int number = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print(number + " ");

                // Increase number after printing
                number++;
            }

            System.out.println();
        }

        sc.close();
    }
}
