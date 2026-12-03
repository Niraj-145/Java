// Calculate Commission Percentage
import java.util.Scanner;
public class commissioncalculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your commission:");
        double commissionamount = sc.nextDouble();

        System.out.print("Enter total sales Revenue: ");
        double salesrevenue = sc.nextDouble();

        double comissionpercent = commissionamount / salesrevenue * 100 ;
        System.out.println("Your Commission percentage is " + (int)comissionpercent + "%");
    }
}