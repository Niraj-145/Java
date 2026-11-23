// 15. Volume Of Prism
import java.util.Scanner;

public class Volumeofprism{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the cross-sectional base area  :");
    double area = sc.nextDouble();

    System.out.print("Enter height of prism :");
    double height = sc.nextDouble();

    double volume = area * height ;
    System.out.println("Volume of Prism is " + volume);
    }
}