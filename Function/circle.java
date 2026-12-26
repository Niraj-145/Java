// Write a program to print the circumference and area of a circle of radius entered by user by defining your own method.

package Function;

import java.util.Scanner;

public class circle{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius :");
        float radius = sc.nextFloat();

        double circumference = circumference(radius);
        double area = area(radius);

        System.out.println("Area of circle is " + area + " and Circumference is " + circumference);
    }

    static double circumference(double r){
        return (2 * 3.14 * r) ; 
    }

    static double area(double r){
        return  3.14 * r * r ;
    }
}