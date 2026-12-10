package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

public class Q05_SumOfNaturalNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        long sum = 0;

        for (int i = 1; i <= num; i++) {
            sum = sum + i;
        }

        System.out.println("Sum : " + sum);

        sc.close();
    }
}
