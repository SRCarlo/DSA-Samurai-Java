package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Print all positive factors.
 * Example: 12 -> 1 2 3 4 6 12
 * Algorithm: Divisibility check
 * Time Complexity: O(N)
 * Space Complexity: O(1), excluding output
 */

import java.util.Scanner;

public class Q06_FindFactors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {

            System.out.println("Enter a positive integer.");

        } else {

            for (int i = 1; i <= n; i++) {

                if (n % i == 0) {

                    System.out.print(i + " ");
                }
            }
        }

        sc.close();
    }
}
