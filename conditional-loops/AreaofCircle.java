//1. Area Of Circle Java Program
import java.util.Scanner;

public class AreaofCircle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle :");
        double r = sc.nextDouble();

        double area = 3.14 * r * r ;
        System.out.println("Area of Circle is :" + area);
    }
}