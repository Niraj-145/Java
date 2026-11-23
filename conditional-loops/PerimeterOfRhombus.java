// 13. Perimeter Of Rhombus
import java.util.Scanner;

public class PerimeterOfRhombus{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of Rhombus :");
        int side = sc.nextInt();

        int Perimeter = 4 * side ;
        System.out.println("Perimeter of RHombus is " + Perimeter);
    }
}