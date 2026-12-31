package Arrays_01.Day11_Array_Reversal_And_Rotation;

/*
 * Problem: Left rotate an array by one position.
 * Example: [10, 20, 30, 40, 50]
 * Output: [20, 30, 40, 50, 10]
 * Explanation: Save the first element and shift left.
 * Algorithm: Temporary variable + shifting.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q03_LeftRotateByOne {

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

            int first = arr[0];

            for (int i = 0; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }

            arr[n - 1] = first;
        }

        System.out.println("After left rotation:");
        for (int value : arr) {
            System.out.print(value + " ");
        }

        sc.close();
    }
}
