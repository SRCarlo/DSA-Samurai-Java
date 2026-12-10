package Java_Basics_00.Day02_Conditions_Loops;

import java.util.Scanner;

public class Q06_MultiplicationTable {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            int result = num * i;

            System.out.println(num + " x " + i + " : " + result);
        }

        sc.close();
    }

}
