package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Find first and last position of target.
 * Example: [5,7,7,8,8,10], target = 8 -> [3,4]
 * Explanation: Perform Binary Search twice.
 * Algorithm: Modified Binary Search.
 * Time Complexity: O(log N)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q10_FirstAndLastPosition {

    public static int findFirst(int[] arr, int target) {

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

        int first = findFirst(arr, target);
        int last = findLast(arr, target);

        System.out.println(first + " " + last);

        sc.close();
    }
}