package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Delete an element at a specific index.
 * Example: [10, 20, 30, 40], index = 1
 * Output: [10, 30, 40]
 * Explanation: Shift elements after the index to the left.
 * Algorithm: Left shifting.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q07_DeleteAtIndex {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter capacity: ");
        int capacity = sc.nextInt();

        int[] arr = new int[capacity];

        System.out.print("Enter current size: ");
        int size = sc.nextInt();

        if (size < 0 || size > capacity) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }

        System.out.println("Enter elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter index to delete: ");
        int index = sc.nextInt();

        if (index < 0 || index >= size) {
            System.out.println("Invalid index");
        } else {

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
