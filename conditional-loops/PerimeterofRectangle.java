// 11. Perimeter Of Rectangle
import java.util.Scanner;
public class PerimeterofRectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length :");
        int length = sc.nextInt();

        System.out.print("Enter breadth :");
        int breadth = sc.nextInt();

        int Perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle is " + Perimeter);
        


    }
}
