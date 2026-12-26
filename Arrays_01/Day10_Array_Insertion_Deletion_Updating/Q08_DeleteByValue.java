package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Delete the first occurrence of a given value.
 * Example: [10, 20, 30, 20, 40], value = 20
 * Output: [10, 30, 20, 40]
 * Explanation: Search for the value and remove its first occurrence.
 * Algorithm: Linear search + left shifting.
 * Logic:
        1. Search for the value.
        2. If found, remember its index.
        3. Shift later elements to the left.
        4. Decrease size.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q08_DeleteByValue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        if (size < 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }

        int[] arr = new int[size];

        System.out.println("Enter elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value to delete: ");
        int value = sc.nextInt();

        int index = -1;

        // Find the first occurrence.
        for (int i = 0; i < size; i++) {
            if (arr[i] == value) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Value not found");
        } else {

            // Shift elements to the left.
            for (int i = index; i < size - 1; i++) {
                arr[i] = arr[i + 1];
            }

            size--;

            System.out.println("After deletion:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
