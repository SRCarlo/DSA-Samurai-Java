package Arrays_01.Day11_Array_Reversal_And_Rotation;

/*
 * Problem: Right rotate an array by one position.
 * Example: [10, 20, 30, 40, 50]
 * Output: [50, 10, 20, 30, 40]
 * Explanation: Save the last element and shift right.
 * Algorithm: Temporary variable + shifting.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q04_RightRotateByOne {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n > 1) {

            int last = arr[n - 1];

            for (int i = n - 1; i > 0; i--) {
                arr[i] = arr[i - 1];
            }

            arr[0] = last;
        }

        System.out.println("After right rotation:");
        for (int value : arr) {
            System.out.print(value + " ");
        }

        sc.close();
    }
}
