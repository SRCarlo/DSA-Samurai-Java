package Arrays_01.Day10_Array_Insertion_Deletion_Updating;

/*
 * Problem: Delete all occurrences of a given value.
 * Example: [10, 20, 10, 30, 10], value = 10
 * Output: [20, 30]
 * Explanation: Keep only elements that are not equal to the target.
 * Algorithm: Two pointers / overwrite.
 * Logic: Use a separate write index. Copy only elements that are not equal to the target value.
          This is an efficient technique called the two-pointer / overwrite approach.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q10_DeleteAllOccurrences {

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
        int target = sc.nextInt();

        int writeIndex = 0;

        // Keep only values different from target.
        for (int readIndex = 0; readIndex < size; readIndex++) {

            if (arr[readIndex] != target) {
                arr[writeIndex] = arr[readIndex];
                writeIndex++;
            }
        }

        // New logical size.
        size = writeIndex;

        System.out.println("After deleting all occurrences:");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
