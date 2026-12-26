// Define a method that returns the product of two numbers entered by user.

package Function;
import java.util.Scanner;

public class product{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number :");
        float num1 = sc.nextFloat();

        System.out.print("Enter second number :");
        float num2 = sc.nextFloat();

        System.out.println("Product is "+ Product(num1, num2));
    }

    static float Product(float a, float b){
        return a * b;
    }
}