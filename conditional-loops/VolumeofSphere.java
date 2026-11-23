// 17. Volume Of Sphere
import java.util.Scanner;

public class VolumeofSphere{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of sphere :");
        float radius = sc.nextFloat();

        double volume = (4 * 3.14 * radius * radius * radius ) / 3 ;
        System.out.println("Volume of Sphere is "+ volume);
    }
}