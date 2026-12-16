package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Find maximum element in an array.
 * Example: [10, 50, 20, 80, 30] -> 80
 * Explanation: Keep track of the largest element.
 * Algorithm: Linear traversal.
 * Logic:
        1. Assume the first element is maximum.
        2. Compare it with every other element.
        3. If a bigger element is found, update maximum.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for input array.
 */

import java.util.Scanner;

public class Q05_FindMaximum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be Empty.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];

        for (int i = 0; i < n; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum : " + max);

        sc.close();

    }

}
