package Arrays_01.Day08_Array_Basics;

import java.util.Scanner;

/*
 * Problem: Find even and odd element sums.
 * Example: [1, 2, 3, 4, 5, 6] -> Even = 12, Odd = 9
 * Explanation: Separate elements using modulus.
 * Algorithm: Array traversal and condition.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for input array.
 */

public class Q10_EvenOddSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        long evenSum = 0;
        long oddSum = 0;

        for (int i = 0; i < n; i++) {

            arr[i] = sc.nextInt();

            if (arr[i] % 2 == 0) {
                evenSum = evenSum + arr[i];
            } else {
                oddSum = oddSum + arr[i];
            }
        }

        System.out.println("Even Sum : " + evenSum);
        System.out.println("Odd Sum : " + oddSum);

        sc.close();
    }

}
