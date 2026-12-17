package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Count occurrences in a sorted array.
 * Example: [2,4,4,4,4,6,8], target = 4 -> 4
 * Explanation: Find first and last occurrence.
 * Algorithm: Two Binary Searches.
 * Time Complexity: O(log N)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q05_CountOccurrences {

    public static int first(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;
        int answer = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                answer = mid;
                high = mid - 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }

    public static int last(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;
        int answer = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                answer = mid;
                low = mid + 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int firstIndex = first(arr, target);
        int lastIndex = last(arr, target);

        int count = 0;

        if (firstIndex != -1) {
            count = lastIndex - firstIndex + 1;
        }

        System.out.println(count);

        sc.close();
    }
}
