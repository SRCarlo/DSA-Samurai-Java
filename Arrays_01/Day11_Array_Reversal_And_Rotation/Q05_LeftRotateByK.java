package Arrays_01.Day11_Array_Reversal_And_Rotation;

/*
 * Problem: Left rotate an array by K positions.
 * Example: [10, 20, 30, 40, 50], K = 2
 * Output: [30, 40, 50, 10, 20]
 * Explanation: Move the first K elements to the end.
 * Algorithm: Repeated left rotation.
 * Logic:
        1. If the array is empty, stop.
        2. Calculate k = k % n.
        3. Repeat the left rotation K times.
 * Time Complexity: O(N * K), after K normalization.
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q05_LeftRotateByK {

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

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        if (n > 0) {

            k = Math.floorMod(k, n);

            for (int rotation = 0; rotation < k; rotation++) {

                int first = arr[0];

                for (int i = 0; i < n - 1; i++) {
                    arr[i] = arr[i + 1];
                }

                arr[n - 1] = first;
            }
        }

        System.out.println("After left rotation:");
        for (int value : arr) {
            System.out.print(value + " ");
        }

        sc.close();
    }
}
