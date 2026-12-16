package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Read and display array elements.
 * Example: [5, 10, 15, 20]
 * Explanation: Store input values and display them.
 * Algorithm: Array traversal.
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Scanner;

public class Q02_ReadAndDisplayArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        sc.close();
    }

}
