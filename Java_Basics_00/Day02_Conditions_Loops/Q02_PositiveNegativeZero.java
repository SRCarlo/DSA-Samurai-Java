package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

public class Q02_PositiveNegativeZero {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("Positive.");
        } else if (num < 0) {
            System.out.println("Negative.");
        } else {
            System.out.println("Zero.");
        }

        sc.close();
    }

}
