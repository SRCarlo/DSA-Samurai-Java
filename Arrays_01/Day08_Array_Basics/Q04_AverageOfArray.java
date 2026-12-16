package Arrays_01.Day08_Array_Basics;

/*
 * Problem: Find average of array elements.
 * Example: [10, 20, 30, 40] -> 25.0
 * Explanation: Divide the total sum by the number of elements.
 * Algorithm: Array traversal.
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Scanner;

public class Q04_AverageOfArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be Empty.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        long sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            sum = sum + arr[i];
        }

        double avg = (double) sum / n;

        System.out.println("Average : " + avg);

        sc.close();
    }

}
