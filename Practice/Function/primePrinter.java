import java.util.Scanner;

public class primePrinter{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the range of number for prime number needed.");
        System.out.print("Enter the starting number :");
        int start = sc.nextInt();

        System.out.print("Enter ending number :");
        int end = sc.nextInt();

        for (int i = start ; i < end ; i++){
            boolean num = isPrime(i);
            if (num == true) System.out.print(i + " ");

        }
    }

    static boolean isPrime(int n){
        if ( n == 1) return false;

        int c = 2;
        while ( c * c <= n){
            if (n % c == 0) return false;
            c++;
        }

        return c * c > n;
    }
}