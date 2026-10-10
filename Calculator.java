import java.util.*;

public class Calculator {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("----------Calculator----------");
      System.out.println("Enter first num :");
      int a = sc.nextInt();
      System.out.println("Enter second num :");
      int b = sc.nextInt();
      System.out.println("---Operation---");
      System.out.println("1 : + (Addition)");
      System.out.println("2 : - (Subtraction)");
      System.out.println("3 : * (Multiplication)");
      System.out.println("4 : / (Division) ");
      System.out.println("5 : % (Modulo or remainder)");
      System.out.println("Choose operation for calculation :");
      int opt = sc.nextInt();
      switch (opt) {
        case 1 : 
        System.out.println( a + " + " + b + " = " + (a + b));
        break;
        case 2 : 
        System.out.println( a + " - " + b + " = " + (a - b));
        break;
        case 3 : 
        System.out.println( a + " * " + b + " = " + (a * b));
        break;
        case 4 : 
        if (b == 0){
          System.out.println("Number can't be 0");
        }
        else {
          System.out.println( a + " / " + b + " = " + (a / b));
        }
        break;
        case 5 :
        System.out.println( a + " % " + b + " = " + (a % b));
        break;
        default : 
        System.out.println("Invalid input");
        break;
      }
    }
}