// 8. Perimeter Of Circle
import java.util.*;
public class PerimeterOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle :");
        int r = sc.nextInt();

        double perimeter = 3.14 * 2 * r ;
        System.out.println("Perimeter of Circle :" + perimeter);
        
    }
}
