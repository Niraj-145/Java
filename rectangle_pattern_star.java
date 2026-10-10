import java.util.*;

public class rectangular_pattern_star {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("No of rows: ");
      int row = sc.nextInt();
      System.out.println("No of columns: ");
      int col = sc.nextInt();
      for(int i = 0 ; i < row; i++){
        for (int j = 0 ; j < col ; j++){
          System.out.print("*");
        }
        System.out.print("\n");
      }
    }
}