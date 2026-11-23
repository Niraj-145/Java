// 10. Perimeter Of Parallelogram
import java.util.Scanner;

public class PerimeterOfParallelogram{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of length :");
        int a = sc.nextInt();

        System.out.print("Enter a another value of length :");
        int b = sc.nextInt();

        int Perimeter = 2*(a+b);
        System.out.println("Perimeter of Parallelogram : " + Perimeter);
    }
}