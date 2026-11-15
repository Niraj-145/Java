import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers :");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.print("Select operator (+,-,*,/) :");
        char op = sc.next().trim().charAt(0);

        if(op == '+'){
            int ans = num1 + num2;
            System.out.print(ans);
        }
        if(op == '-'){
            int ans = num1 - num2;
            System.out.print(ans);
        }
        if(op == '*'){
            int ans = num1 * num2;
            System.out.print(ans);
        }
        if(op == '/'){
            double ans = num1 / num2;
            System.out.print(ans);
        }

        
    }
}
