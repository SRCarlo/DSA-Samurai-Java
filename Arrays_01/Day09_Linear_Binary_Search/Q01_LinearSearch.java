package Arrays_01.Day09_Linear_Binary_Search;

/*
 * Problem: Search an element using Linear Search.
 * Example: [10,20,30,40,50], target = 30 -> 2
 * Explanation: Check elements one by one.
 * Algorithm: Linear Search.
 * Time Complexity: O(N)
 * Space Complexity: O(1) auxiliary.
 */

import java.util.Scanner;

public class Q01_LinearSearch {

    public static int search(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return i;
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