package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Find largest element in a sorted array.
 * Example: [10,20,30,40,50] -> 50
 * Explanation: The last element is the largest.
 * Algorithm: Direct array access.
 * Time Complexity: O(1)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q08_LargestInSortedArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be empty");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(arr[n - 1]);

        sc.close();
    }
}
