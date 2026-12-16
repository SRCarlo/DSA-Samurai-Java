package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Find minimum element in an array.
 * Example: [10, 50, 20, 80, 30] -> 10
 * Explanation: Keep track of the smallest element.
 * Algorithm: Linear traversal.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for input array.
 */

import java.util.Scanner;

public class Q06_FindMinimum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be Empty.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int min = arr[0];

        for (int i = 0; i < n; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Minimum : " + min);

        sc.close();
    }
}
