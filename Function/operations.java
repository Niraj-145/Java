// Take in two numbers and an operator (+, -, *, /) and calculate the value.

import java.util.Scanner;

public class operations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers :");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        System.out.print("Enter operator to perform operations (+, -, *, /)");
        String op = sc.nextLine();
        calculations(num1, num2 , op);
        

    }

    static void calculations(double x, double y , String z) {

        switch (z) {
            case "+":
                System.out.println(x + y); 
                break;
            case "-":
                System.out.println(x - y); 
                break;
            case "*":
                System.out.println(x * y); 
                break;
            case "/":
                System.out.println(x / y); 
                break;
            default:
                System.out.print("Invalid Operator !!!");
        }
    }
}