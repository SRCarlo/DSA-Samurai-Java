package Java_Basics_00.Day01_Introduction_To_DSA;

import java.util.Scanner;

public class Q07_AverageOfThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextInt();
        double b = sc.nextInt();
        double c = sc.nextInt();

        double avg = (a + b + c) / 3.0;

        System.out.println(avg);

        sc.close();
    }

}
