// 24. Take integer inputs till the user enters 0 and print the sum of all numbers
// (HINT: while loop)
import java.util.Scanner;

public class conditionloop{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num :");
         int num = sc.nextInt();
         int sum = 0;
         while( num != 0){
            sum = sum + num;
            System.out.println( num );
            System.out.print("Enter a num :");
            int a = sc.nextInt();
            num = a;
         }
         System.out.print( "Sum =" + sum );
    }
}