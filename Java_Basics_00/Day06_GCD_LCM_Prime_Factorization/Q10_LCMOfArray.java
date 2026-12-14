package Java_Basics_00.Day06_GCD_LCM_Prime_Factorization;
/*
 * Problem: Find LCM of an array.
 * Example: [2, 3, 4] -> 12
 * Explanation: Calculate LCM successively.
 * Algorithm: LCM(a,b) = (a / GCD(a,b)) * b.
 * Time Complexity: O(N * log(M)), approximately.
 * Space Complexity: O(1), excluding input storage.
 */

import java.util.Scanner;

public class Q10_LCMOfArray {

    public static long gcd(long a, long b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            long remainder = a % b;

            a = b;
            b = remainder;
        }

        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size.");
            sc.close();
            return;
        }

        long result = 1;

        for (int i = 0; i < n; i++) {

            long number = sc.nextLong();

            if (result == 0 || number == 0) {
                result = 0;
            } else {
                long divisor = gcd(result, number);
                result = Math.abs((result / divisor) * number);
            }
        }

        System.out.println(result);

        sc.close();
    }
}
