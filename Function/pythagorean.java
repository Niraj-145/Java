// Write a function to check if a given triplet is a Pythagorean triplet or not.

package Function;

import java.util.Scanner;

public class pythagorean{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers :");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        System.out.println(pythagoreantriplet(num1, num2, num3));
    }

    static boolean pythagoreantriplet(int a, int b, int c){
        if( a>b && a>c){
            return a*a == (b*b) + (c*c);
        }else if( b>a && b>c){
            return b*b == (a*a) + (c*c);
        }else if( c>a && c>b){
            return c*c == (a*a) + (b*b);
        }else return false;

    }
}