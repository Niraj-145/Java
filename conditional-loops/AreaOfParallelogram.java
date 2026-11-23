// 5. Area Of Parallelogram
import java.util.*;
public class AreaOfParallelogram {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter height of Rectangle :");
        int height = sc.nextInt();

        System.out.print("Enter base of Rectangle :");
        int base = sc.nextInt();

        double area = height * base;
        System.out.println("Area of Parallelogram is :" + area); 

   }
}
