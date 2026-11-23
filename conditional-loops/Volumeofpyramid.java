// 18. Volume Of Pyramid
import java.util.Scanner;

public class Volumeofpyramid{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Base area of pyramid :");
        float area = sc.nextFloat();

        System.out.print("Enter height of pyramid :");
        float height = sc.nextFloat();

        double volume = (area * height) / 3;
        System.out.println("Volume of pyramid is " + volume);
        
    }
}