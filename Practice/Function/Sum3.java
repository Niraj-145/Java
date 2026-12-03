import java.util.Scanner;
public class Sum3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number :");
        int num1 = sc.nextInt();

        System.out.print("Enter second number :");
        int num2 = sc.nextInt();

        int ans = sum(num1,num2);
        System.out.println("Sum of " + num1 + " & " + num2 + " is " + ans );
    }
    static int sum(int a, int b){
        int sum = a + b;
        return sum;
    }
}