package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Search using Binary Search.
 * Example: [10,20,30,40,50,60], target = 50 -> 4
 * Explanation: Divide the sorted search range into halves.
 * Algorithm: Iterative Binary Search.
 * Time Complexity: O(log N)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q02_BinarySearch {

    public static int search(int[] arr, int target) {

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

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        System.out.println(search(arr, target));

        sc.close();
    }
}