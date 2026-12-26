// Write a function that returns the sum of first n natural numbers.

package Function;
import java.util.Scanner;

public class sumOfN{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        System.out.println(sumofn(n));
    }

    static int sumofn(int num){
        int sum = 0;
        for (int i = 1; i <= num ; i++){
            sum += i;
        }
        return sum;
    }
}