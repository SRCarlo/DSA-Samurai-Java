package Arrays_01.Day11_Array_Reversal_And_Rotation;

/*
 * Problem: Reverse an array using another array.
 * Example: [1, 2, 3, 4]
 * Output: [4, 3, 2, 1]
 * Explanation: Copy elements in reverse order.
 * Algorithm: Reverse traversal.
 * Logic: Copy the last element of the original array into the first position of the new array, and continue.
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Scanner;

public class Q02_ReverseArrayUsingNewArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid size.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        int[] reversed = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            reversed[i] = arr[n - 1 - i];
        }

        System.out.println("Reversed array:");
        for (int i = 0; i < n; i++) {
            System.out.print(reversed[i] + " ");
        }

        sc.close();
    }
}
