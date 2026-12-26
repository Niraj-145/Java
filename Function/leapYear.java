// Input a year and find whether it is a leap year or not.

import java.util.Scanner;

public class leapYear{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year :");
        int year = sc.nextInt();

        leap(year);
    }

    static void leap(int y){
        if(y%4 == 0) System.out.println(y + " is a leap year.");
        else if (y%4 != 0 ) System.out.println(y + " is not a leap year.");
        else System.out.println("Enter a valid year.");
    }
}