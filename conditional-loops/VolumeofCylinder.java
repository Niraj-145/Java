// 16. Volume Of Cylinder
import java.util.Scanner;

public class VolumeofCylinder{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of cylinder :");
        float radius = sc.nextFloat();

        System.out.print("Enter height of Cylinder :");
        float height = sc.nextFloat();

        double Volume = 3.14 * radius * radius * height ;
        System.out.println("Volume of Cylinder is " + Volume);
        
    }
}