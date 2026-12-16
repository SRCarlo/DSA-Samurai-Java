package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Copy one array into another.
 * Example: [10, 20, 30, 40] -> [10, 20, 30, 40]
 * Explanation: Copy each element at the same index.
 * Algorithm: Array traversal.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for the copied array.
 */

import java.util.Scanner;

public class Q09_CopyArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] original = new int[n];
        int[] copy = new int[n];

        for (int i = 0; i < n; i++) {
            original[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            copy[i] = original[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(copy[i] + " ");
        }

        sc.close();
    }

}
