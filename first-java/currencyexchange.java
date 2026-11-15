import java.util.Scanner;
public class currencyexchange {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter values in rupees :");
        float rup = sc.nextFloat();

        double USD = 0.011 * rup;
        
        System.out.println(USD + " USD");
    }
}
