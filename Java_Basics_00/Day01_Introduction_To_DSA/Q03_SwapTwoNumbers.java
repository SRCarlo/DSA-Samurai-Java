package Java_Basics_00.Day01_Introduction_To_DSA;

import java.util.Scanner;

public class Q03_SwapTwoNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int temp = a;
        a = b;
        b = temp;
        
        System.out.println(a);
        System.out.println(b);
        sc.close();

    }
}
