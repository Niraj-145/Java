// Calculate Average Of N Numbers

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("To stop enter '0");
        System.out.print("Enter a num :");
        int num = sc.nextInt();
        int sum = 0;
        int count = 0;
        while (num != 0) {
            sum = sum + num;
            System.out.print("Enter a num :");
            num = sc.nextInt();
            count++;
        }
        if (count > 0) {
            double average =(double)sum /count;
            System.out.println(sum);
            System.out.println(count);
            System.out.println("Average is " + average);

        }
    }
}