// 3. Area Of Rectangle Program 
import java.util.Scanner;
public class AreaofRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of Rectangle :");
        int length = sc.nextInt();

        System.out.print("Enter breadth of Rectangle :");
        int breadth = sc.nextInt();

        double area = length * breadth;
        System.out.println("Area of Rectangle is :" + area);

    }
}
