package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Insert a value into a sorted array.
 * Example: [10, 20, 30, 40], insert 25
 * Output: [10, 20, 25, 30, 40]
 * Explanation: Find the correct sorted position and shift elements.
 * Algorithm: Linear search + right shifting.
 * Logic: Find the first element greater than the new value, then shift elements right from that position.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q09_InsertIntoSortedArray {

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

        System.out.println("Enter sorted elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Check that the input is sorted.
        boolean sorted = true;

        for (int i = 1; i < size; i++) {
            if (arr[i] < arr[i - 1]) {
                sorted = false;
                break;
            }
        }

        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        if (!sorted) {
            System.out.println("Array is not sorted");
        } else if (size == capacity) {
            System.out.println("Array is full");
        } else {

            int index = 0;

            // Find the first position where value belongs.
            while (index < size && arr[index] <= value) {
                index++;
            }

            // Shift elements to the right.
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
