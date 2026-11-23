// 22. [Subtract the Product and Sum of Digits of an Integer]
import java.util.Scanner;

public class calculation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an Integer :");
        int integer = sc.nextInt();

        int sum = 0;
        int product = 1;
        int count = 0;

        while (integer > 0){
            int temp = integer % 10;
            product = product * temp;
            sum = sum + temp;
            integer = integer / 10;
        }

        int Result = product - sum;
        System.out.println("Subtract the Product and Sum of Digits of an Integer :" + Result);
       
    }
}