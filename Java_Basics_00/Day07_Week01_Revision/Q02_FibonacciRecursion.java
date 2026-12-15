package Java_Basics_00.Day07_Week01_Revision;

/*
 * Problem: Find Fibonacci number using recursion.
 * Example: n = 6 -> 8
 * Explanation: F(n) = F(n-1) + F(n-2).
 * Algorithm: Recursive approach.
 * Time Complexity: O(2^N)
 * Space Complexity: O(N) call stack.
 */

public class Q02_FibonacciRecursion {

    public static long fibonacci(int n) {

        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        int n = 6;

        System.out.println(fibonacci(n));
    }
}