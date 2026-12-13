package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Find sum of positive factors.
 * Example: 12 -> 28
 * Algorithm: Divisibility check and accumulation
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q08_SumOfFactors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {

            System.out.println("Enter a positve Integer.");

        } else {

            long sum = 0;

            for (int i = 1; i <= n; i++) {

                if (n % i == 0) {

                    sum = sum + i;
                }
            }

            System.out.println("Sum of Factors : " + sum);
        }

        sc.close();
    }
}
