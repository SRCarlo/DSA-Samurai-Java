package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Find smallest element in a sorted array.
 * Example: [10,20,30,40,50] -> 10
 * Explanation: The first element is the smallest.
 * Algorithm: Direct array access.
 * Time Complexity: O(1)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q07_SmallestInSortedArray {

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

        System.out.println(arr[0]);

        sc.close();
    }
}