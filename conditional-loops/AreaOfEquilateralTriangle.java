// 7. Area Of Equilateral Triangle
import java.util.*;
public class AreaOfEquilateralTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of side :");
        int a = sc.nextInt();

        double area =  0.433 * a * a ;
        System.out.println("Area of Equilateral Triangle :" + area);
    }
}
