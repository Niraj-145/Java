import java.util.*;
public class even_till_n {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter n number :");
      int n = sc.nextInt();
      for ( int i = 0 ; i <= n ; i++){
        if ( i % 2 == 0){
          System.out.println(i);
        }
      }
    }
}