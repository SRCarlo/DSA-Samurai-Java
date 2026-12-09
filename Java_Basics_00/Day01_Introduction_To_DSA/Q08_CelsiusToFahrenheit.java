package Java_Basics_00.Day01_Introduction_To_DSA;

import java.util.Scanner;

public class Q08_CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        System.out.println(fahrenheit);

        sc.close();

    }

}
