// 6. Area Of Rhombus
 
import java.util.Scanner;
public class AreaOfRhombus {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of Diagonal 1:");
        int d1 = sc.nextInt();

        System.out.print("Enter value of Diagonal 2:");
        int d2 = sc.nextInt();

        double area = 0.5 * d1 * d2;
        System.out.println("Area of Rhombus :" + area);
    }
}
