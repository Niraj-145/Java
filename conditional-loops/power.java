// Calculate power in java
import java.util.Scanner;

public class power{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the base :");
        int base = sc.nextInt();

        System.out.print("Enter the exponent :");
        int expo = sc.nextInt();

        long result = 1;

        for(int i = 0; i < expo ; i++){
            result *= base;
        }

        System.out.println(result);
    }
}