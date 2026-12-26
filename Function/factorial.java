//Write a program to print the factorial of a number by defining a method named 'Factorial'.

package Function;

import java.util.Scanner;
public class factorial{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number :");
        int num = sc.nextInt();
        
        System.out.println(factorialOf(num));
    }

    static int factorialOf(int n){
        int factorial = n;
        for (int i =1 ; i < n; i++){
            factorial = factorial * (n-i);
        }
        return factorial;
    }
}