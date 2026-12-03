//Calculate Discount Of Product

import java.util.*;

public class Discount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product rate :");
        int rate = sc.nextInt();

        System.out.print("Enter Discount rate: ");
        int discount = sc.nextInt();

        double discountprice = rate * discount / 100;
        System.out.println("Your Discount Price of product is " + discountprice);

        double finalrate = rate - discountprice;
        double finalprice = Math.round(finalrate);
        System.out.println("Final price of product is " + finalprice);

    }
}