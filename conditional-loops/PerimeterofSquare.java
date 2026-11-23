// 12. Perimeter Of Square
import java.util.Scanner;
public class PerimeterofSquare {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of square :");
        int side = sc.nextInt();

        int Perimeter = 4 * side ;
        System.out.println("Perimeter of square is " + Perimeter);
    }
}
