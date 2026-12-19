package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Insert an element at the end of an array.
 * Example: [10, 20, 30], insert 40
 * Output: [10, 20, 30, 40]
 * Explanation: Add the new element at the next free position.
 * Algorithm: Direct insertion at the logical end.
 * Logic: Check free capacity, put the value at arr[size], and increase size.
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q02_InsertAtEnd {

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

        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        if (size == capacity) {
            System.out.println("Array is full");
        } else {
            arr[size] = value;
            size++;

            System.out.println("After insertion:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
