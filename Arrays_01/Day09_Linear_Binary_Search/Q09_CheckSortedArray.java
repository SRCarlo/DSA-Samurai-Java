package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Check whether an array is sorted.
 * Example: [1,2,3,4,5] -> Sorted
 * Explanation: Each element must be <= the next element.
 * Algorithm: Linear traversal.
 * Time Complexity: O(N)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q09_CheckSortedArray {

    public static boolean isSorted(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(
                isSorted(arr) ? "Sorted" : "Not Sorted");

        sc.close();
    }
}