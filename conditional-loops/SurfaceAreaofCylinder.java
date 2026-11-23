// 19. Curved Surface Area Of Cylinder
import java.util.*;

public class SurfaceAreaofCylinder{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius of Cylinder :");
        float radius = input.nextFloat();

        System.out.print("Enter height of Cylinder :");
        float height = input.nextFloat();

        double CSA = 2 * 3.14 * radius * height ;
        System.out.println("Curved Surface area of Cylinder is " + CSA);

    }
}