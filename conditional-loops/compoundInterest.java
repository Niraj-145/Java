import java.util.Scanner;

public class compoundInterest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ennter Principal Amount :");
        int principalAmount = sc.nextInt();
        int p = principalAmount;

        System.out.print("Enter Annual Interest rate :");
        int interestRate = sc.nextInt();
        int R = interestRate ;

        System.out.print("Enter time in years :");
        int years = sc.nextInt();
        int T = years;

        float result = 1 ;

        for(int i = 0; i < T; i++){
            result *= (1 + R);
        }

        float amount = p + result;

        float compoundInterest = amount - principalAmount;

        System.out.println("Compound Interest is :" + compoundInterest);

        
    }
}