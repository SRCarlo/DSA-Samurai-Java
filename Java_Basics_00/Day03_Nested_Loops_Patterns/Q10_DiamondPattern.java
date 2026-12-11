package Java_Basics_00.Day03_Nested_Loops_Patterns;

/*
 * Problem: Print a diamond star pattern.
 * Example: N = 4
 * Output:
 
                  *
                * * *
              * * * * *
            * * * * * * *
              * * * * *
                * * *
                  *
                  
 * Algorithm: Two nested-loop sections
 * Logic:
       A diamond combines:
                    - An increasing pyramid.
                    - A decreasing inverted pyramid, without repeating the middle row.
 * Time Complexity: O(N^2)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q10_DiamondPattern {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    // Upper half including middle row
    for (int i = 1; i <= n; i++) {

      // Leading spaces
      for (int j = 1; j <= n - i; j++) {
        System.out.print("  ");
      }

      // Stars
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("* ");
      }

      System.out.println();
    }

    // Lower half, excluding middle row
    for (int i = n - 1; i >= 1; i--) {

      // Leading spaces
      for (int j = 1; j <= n - i; j++) {
        System.out.print("  ");
      }

      // Stars
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("* ");
      }

      System.out.println();
    }

    sc.close();
  }
}
