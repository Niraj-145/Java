//Factorial Program In Java

import java.util.Scanner;

public class factorial{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n:");
        int n = sc.nextInt();

        int factorial = n;

       for (int i = 1; i < n ; i++){
        factorial = factorial * (n - i);
       }
       System.out.println("Factorial of "+ n + " is " + factorial);
    }
}