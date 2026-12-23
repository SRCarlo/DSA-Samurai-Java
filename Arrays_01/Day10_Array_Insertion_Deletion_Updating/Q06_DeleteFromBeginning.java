package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Delete the first element.
 * Example: [10, 20, 30, 40]
 * Output: [20, 30, 40]
 * Explanation: Shift all remaining elements left.
 * Algorithm: Left shifting.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q06_DeleteFromBeginning {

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

            for (int i = 0; i < size - 1; i++) {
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
