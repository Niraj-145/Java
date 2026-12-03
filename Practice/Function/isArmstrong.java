import java.util.Scanner;

public class isArmstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a three-digit number:");
        int num = sc.nextInt();

        boolean ans = Armstrong(num);
        System.out.println(ans);
    }

    static boolean Armstrong(int n) {
        int original = n;
        int sum = 0;

        while (n != 0) {
            int rem = n % 10;
            sum = sum + (rem * rem * rem);
            n /= 10;
        }

        return sum == original;

    }
}