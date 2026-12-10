package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

public class Q03_LargestOfThree {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int largest = a;

        if (b > largest) {
            largest = b;
        }

        if (c > largest) {
            largest = c;
        }

        System.out.println("Largest : " + largest);

        sc.close();
    }
}
