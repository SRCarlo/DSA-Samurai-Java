package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Print all elements of an array.
 * Example: [10, 20, 30, 40, 50]
 * Explanation: Visit every index and print its value.
 * Algorithm: Array traversal.
 * Logic:
        1. Read the array size.
        2. Create an integer array.
        3. Read N elements.
        4. Use a loop to print every element.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for input array.
 */

import java.util.Scanner;

public class Q01_PrintArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();

    }
}
