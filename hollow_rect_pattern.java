import java.util.*;

public class hollow_rect_pattern {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter no. of row :");
      int row = sc.nextInt();
        //somthindbh is beter
      System.out.print("Enter no. of col :");
      int col = sc.nextInt();

      for (int i = 0; i < row; i++){
        for (int j = 0; j< col; j++){
          if (i == 0 || j == 0 || i == row-1|| j == col-1)
            System.out.print("*");
          else 
            System.out.print(" ");
        }
        System.out.println("");
      }
    }
}
