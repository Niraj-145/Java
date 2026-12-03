import java.util.Scanner;
public class Sum2{
    public static void main(String[] args){
        int ans = sum();
        System.out.print(ans);
    }
    static int sum(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st Number:");
        int num1 = sc.nextInt();

        System.out.print("Enter 2nd Number :");
        int num2 = sc.nextInt();

        int sum = num1 + num2;

        return sum;
    }
}