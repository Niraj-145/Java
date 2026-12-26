// Write a program to print the sum of two numbers entered by user by defining your own method.
package Function;
import java.util.Scanner;

public class sum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number :");
        float num1 = sc.nextFloat();

        System.out.print("Enter second number :");
        float num2 = sc.nextFloat();

        System.out.println("Sum is "+ Sum(num1, num2));
    }

    static float Sum(float a, float b){
        return a + b;
    }
}