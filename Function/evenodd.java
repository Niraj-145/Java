// Define a program to find out whether a given number is even or odd
package Function;

import java.util.Scanner;

public class evenodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :");
        float num = sc.nextFloat();

        evenod(num);

    }

    static void evenod(float x) {
        if (x % 2 == 0)
            System.out.println(x + " is Even");
        else
            System.out.println(x + " is Odd");
    }
}