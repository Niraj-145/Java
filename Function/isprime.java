// Define a method to find out if a number is prime or not.

package Function;

import java.util.Scanner;

public class isprime{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :");
        int num = sc.nextInt();

        boolean result = isPrime(num);
        System.out.println(result);
    }

    static boolean isPrime(int num){
        int c =2;
        while (c * c < num ){
            if (num == 1) return false;
            if (num%c ==0){
                return false;
            }
            c++;

        }
        return  c * c > num;
    }
}