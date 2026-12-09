package Java_Basics_00.Day01_Introduction_To_DSA;

import java.util.Scanner;

public class Q02_SumOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = a + b;
        System.out.println(sum);
        sc.close();
    }

}
