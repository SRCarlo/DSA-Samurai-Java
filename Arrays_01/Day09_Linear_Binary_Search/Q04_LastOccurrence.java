package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Find last occurrence of target.
 * Example: [2,4,4,4,4,6,8], target = 4 -> 4
 * Explanation: After a match, continue searching right.
 * Algorithm: Modified Binary Search.
 * Time Complexity: O(log N)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q04_LastOccurrence {

    public static int findLast(int[] arr, int target) {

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

        System.out.println(findLast(arr, target));

        sc.close();
    }
}