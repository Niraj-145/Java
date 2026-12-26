// Write a function to find if a number is a palindrome or not. Take number as parameter.



import java.util.Scanner;
public class palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nummber :");
        int num = sc.nextInt();

        System.out.println(ispalindrome(num));

    }

    static boolean ispalindrome(int x){
        int original = x;
        int n = 0;
        while( original != 0){
            int a = original%10;
            n = (n * 10) + a;
            original = original/10;
        }
        if(n == x) return true;
        else return false;
    }
}