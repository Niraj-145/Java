//Define two methods to print the maximum and the minimum number respectively among three numbers entered by the user.
package Function;

import java.util.*;
import java.io.*;

public class minmax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers :");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        double num3 = sc.nextDouble();

        double max = max(num1, num2, num3);
        double min = min(num1, num2, num3);

        System.out.println("Largest of three is " + max);
        System.out.println("Smallest of three is " + min);

    }

    static double max(double a, double b, double c) {
        return Math.max(a, Math.max(b, c));
    }

    static double min(double a, double b, double c) {
        return Math.min(a, Math.min(b, c));
    }
}