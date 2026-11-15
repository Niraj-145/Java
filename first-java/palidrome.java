import java.util.Scanner;
public class palidrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String");
        int num = sc.nextInt();
        int x = num;
        int nEw = 0;

        while (num > 0){
            int a = num % 10 ;
            nEw = (nEw * 10) + a;
            num = num / 10;
        }

        if(x == nEw) System.out.println("It is palindrome");
        else System.out.println("It is not palindrome");
    }
}
