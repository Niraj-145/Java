// 4. Area Of Isosceles Triangle 
import java.util.Scanner;
public class AreaOfIsoscelesTriangle {
    

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the height of triangle :");
        int h = sc.nextInt();

        System.out.print("Enter the base of triangle :");
        int b = sc.nextInt();

        double area = 0.5 * b * h;
        System.out.println("Area of Triangle :" + area);
        
    }

}
