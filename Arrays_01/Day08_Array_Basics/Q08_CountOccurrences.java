package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Count occurrences of a target.
 * Example: [10, 20, 10, 30, 10, 40, 10], target = 10 -> 4
 * Explanation: Count each matching element.
 * Algorithm: Linear traversal.
 * Logic: Every time an element equals the target, increase the counter.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for input array.
 */

import java.util.Scanner;

public class Q08_CountOccurrences {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int count = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == target) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }

}
