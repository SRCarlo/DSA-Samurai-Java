package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

public class Q01_EvenOrOdd {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("Even.");
        } else {
            System.out.println("Odd.");
        }

        sc.close();

    }

}
