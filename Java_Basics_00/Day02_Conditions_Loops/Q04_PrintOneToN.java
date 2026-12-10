package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

public class Q04_PrintOneToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        for (int i = 1; i <= num; i++) {
            System.out.println(i + " ");
        }

        sc.close();
    }

}
