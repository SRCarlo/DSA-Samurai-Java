package Java_Basics_00.Day05_Factorial_Prime_Numbers;

/*
 * Problem: Check whether a number is prime.
 * Example: 7 -> Prime
 * Algorithm: Trial division
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class Q03_CheckPrimeBasic {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if (num < 2) {

            System.out.println("Not Prime.");

        } else {
            boolean isPrime = true;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println("Prime.");
            } else {
                System.out.println("Not Prime.");
            }
        }

        sc.close();
    }

}
