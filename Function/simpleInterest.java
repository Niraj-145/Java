// Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.

import java.util.Scanner;

public class simpleInterest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal Amount :");
        int Principal = sc.nextInt();

        System.out.print("Enter Interest Rate (in %) :");
        int ROI = sc.nextInt();

        System.out.print("Enter time (in year) :");
        int Time = sc.nextInt();

        double simpleinterest = simpleinterest(Principal, ROI, Time);
        System.out.println("Simple Interest :" + simpleinterest);
     
    }

    static Double simpleinterest(double x, double y, double z){
        return (x * y * z)/100;
    }
}