package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Find Search Insert Position.
 * Example: [1,3,5,6], target = 2 -> 1
 * Explanation: Find the first position where arr[index] >= target.
 * Algorithm: Binary Search.
 * Time Complexity: O(log N)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q06_SearchInsertPosition {

    public static int searchInsert(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        System.out.println(searchInsert(arr, target));

        sc.close();
    }
}