package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Insert an element at a given index.
 * Example: [10, 20, 30, 40], index = 2, value = 25
 * Output: [10, 20, 25, 30, 40]
 * Explanation: Shift elements from the given index to the right.
 * Algorithm: Right shifting and insertion.
 * Logic: Validate the index, shift elements from right to left, insert the value, and increase size.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q04_InsertAtIndex {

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

        System.out.print("Enter insertion index: ");
        int index = sc.nextInt();

        System.out.print("Enter value: ");
        int value = sc.nextInt();

        if (size == capacity) {
            System.out.println("Array is full");
        } else if (index < 0 || index > size) {
            System.out.println("Invalid index");
        } else {

            for (int i = size - 1; i >= index; i--) {
                arr[i + 1] = arr[i];
            }

            arr[index] = value;
            size++;

            System.out.println("After insertion:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
