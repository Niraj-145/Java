// A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she is eligible to vote.
package Function;
import java.util.Scanner;

public class voterEligible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age :");
        float age = sc.nextFloat();

        Eligibility(age);

    }

    static void Eligibility(float x) {
        if (x >= 18)
            System.out.println("You are eligible to vote.");
        else
            System.out.println("You are under age .");
    }
}