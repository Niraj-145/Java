// 20. Total Surface Area Of Cube
import java.util.*;

public class SurfaceAreaofCube{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of sides");
        float side = sc.nextFloat();

        double TSA = 6 * side ;
        System.out.println("Total surface area of cube is " + TSA);
    }
}