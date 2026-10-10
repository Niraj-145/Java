import java.util.*;

public class table_of_n_value {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter table no :");
      int n = sc.nextInt();
      for ( int i = n ; i <= n*10 ; i=i+n){
        System.out.println(i);
      }
      
    }
}