// 9. Perimeter Of Equilateral Triangle
import java.util.*;
public class PerimeterOfEquilateralTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of side :");
        int a = sc.nextInt();

        double perimeter = 3 * a;
        System.out.println("Perimeter of Equilateral Triangle :" + perimeter);
    }
}
