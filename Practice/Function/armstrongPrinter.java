import java.util.Scanner;

public class armstrongPrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a range number to print between armstrong number.");
        System.out.print("Enter starting number:");
        int start = sc.nextInt();

        System.out.print("Enter ending number:");
        int end = sc.nextInt();

        for (int i = start; i < end; i++) {
            boolean ans = isArmstrong(i);
            if (ans == true)
                System.out.print(i + " ");
        }
    }

    static boolean isArmstrong(int n) {
        int original = n;
        int sum = count(n);

        return sum == original;
    }

    static int count(int n) {
        int m = n;
        int count = 0;
        while (m != 0) {
            m /= 10;
            count++;
        }

        int sum = 0;
        while (n != 0) {
            int rem = n % 10;
            int power = 1;
            int temp = count;
            while (temp != 0) {
                power *= rem;
                temp--;
            }
            sum += power;
            n /= 10;
        }
        return sum;
    }
}