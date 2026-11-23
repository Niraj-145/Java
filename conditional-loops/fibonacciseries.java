// 21. Fibonacci Series In Java Programs
import java.util.*;

public class fibonacciseries{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth value :");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        int count = 2;

        for (int i = 0; i < n; i++){
            int temp = a + b;
            System.out.print(a + " " );
            a = b;
            b = temp ;
            count++;
        }
    }
}