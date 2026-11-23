// 25. Take integer inputs till the user enters 0 and print the largest number from all.
import java.util.Scanner;

public class largestloop{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number :");
        int a = sc.nextInt();
        int temp;

        while(a != 0){
            System.out.print("Enter a number :");
            int b = sc.nextInt();
            if (b > a)  a = b;
            System.out.println(a);
        }

        System.out.print(a + " is largest.");
    }
}