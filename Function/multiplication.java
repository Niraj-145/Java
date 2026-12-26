// Take a number as input and print the multiplication table for it.

import java.util.Scanner;

public class multiplication{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number :");
        int num1 = sc.nextInt();

        System.out.print("Enter Second number :");
        int num2 = sc.nextInt();

        int result = product(num1 ,num2);
        System.out.println("product of " + num1 + " and " + num2 + " is " + result);
    }
    static int product(int x, int y){
        return x * y;
    }
}