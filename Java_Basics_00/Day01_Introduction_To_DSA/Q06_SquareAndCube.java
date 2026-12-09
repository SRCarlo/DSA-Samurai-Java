package Java_Basics_00.Day01_Introduction_To_DSA;

import java.util.Scanner;

public class Q06_SquareAndCube {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        long square = (long) num * num;

        long cube = (long) num * num * num;

        System.out.println("Square : " + square);
        System.out.println("Cube : " + cube);

        sc.close();

    }

}
