package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Delete the last element.
 * Example: [10, 20, 30, 40]
 * Output: [10, 20, 30]
 * Explanation: Reduce the logical size by one.
 * Algorithm: Decrease size.
 * Logic: Decrease the logical size by one. No shifting is required.
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q05_DeleteFromEnd {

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

        if (size == 0) {
            System.out.println("Array is empty");
        } else {

            size--;

            System.out.println("After deletion:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
