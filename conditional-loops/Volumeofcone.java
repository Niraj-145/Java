// 14. Volume Of Cone Java Program
import java.util.Scanner;

public class Volumeofcone{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of cone :");
        int radius = sc.nextInt();

        System.out.print("Enter height of cone :");
        int height = sc.nextInt();

        double Volume = (3.14 * radius * radius * height)/ 3;
        System.out.println("Volume of cone is "+ Volume);
    }
}