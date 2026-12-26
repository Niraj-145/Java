// Write a function that returns all prime numbers between two given numbers.

package Function;

import java.util.Scanner;

public class primenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number :");
        int startnum = sc.nextInt();

        System.out.print("Enter ending number :");
        int endnum = sc.nextInt();

        numselector(startnum, endnum);

    }

    static void numselector(int start, int end) {
        for (int i = start; i < end; i++) {
            boolean num = prime(i);
            if (num == true)
                System.out.print(i + " ");
        }
    }

    static boolean prime(int num) {
        if (num == 1)
            return false;
        int c = 2;
        while (c * c <= num) {
            if (num % c == 0)
                return false;
            c++;
        }
        return c * c > num;
    }
}
