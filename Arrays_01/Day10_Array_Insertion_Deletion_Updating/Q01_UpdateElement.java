package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Update an element at a given index.
 * Example: [10, 20, 30], index = 1, value = 99
 * Output: [10, 99, 30]
 * Explanation: Replace the existing value at the given index.
 * Algorithm: Direct array assignment.
 * Logic: Check that the index is valid, then replace the value directly.
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */
import java.util.Scanner;

public class Q01_UpdateElement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter array Elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter index to Update: ");
        int index = sc.nextInt();

        System.out.print("Enter new Value: ");
        int value = sc.nextInt();

        if (index < 0 || index >= size) {
            System.out.println("Invalid Index");
        } else {
            arr[index] = value;

            System.out.println("Updated Array:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}