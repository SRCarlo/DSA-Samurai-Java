package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Find an element using Linear Search.
 * Example: [10, 20, 30, 40, 50], target = 30 -> index 2
 * Explanation: Compare each element with the target.
 * Algorithm: Linear Search.
 * Time Complexity: O(N)
 * Space Complexity: O(N) for input array.
 */

import java.util.Scanner;

public class Q07_LinearSearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int index = -1;

        for (int i = 0; i < n; i++) {

            if (arr[i] == target) {

                index = i;
                break;
            }
        }

        System.out.println(index);

        sc.close();
    }

}
