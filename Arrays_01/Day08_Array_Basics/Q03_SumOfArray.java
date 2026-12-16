package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Find sum of array elements.
 * Example: [10, 20, 30, 40, 50] -> 150
 * Explanation: Add each element to a running sum.
 * Algorithm: Array traversal.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for input array.
 */

import java.util.Scanner;

public class Q03_SumOfArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        long sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }

        System.out.println("Sum : " + sum);

        sc.close();
    }

}
