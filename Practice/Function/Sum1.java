import java.util.Scanner;
public class Sum1 {
    public static void main(String[] args){
        sum();
    }
    static void sum(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a first number :");
        int num1 = sc.nextInt();

        System.out.print("Enter 2nd number :");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        System.out.println("Sum = " + sum);

        sc.close();
    }

}