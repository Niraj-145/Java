// Write a program that will ask the user to enter his/her marks (out of 100). Define a method that will display grades according to the marks entered as below:

package Function;

import java.util.Scanner;

public class grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks (out of 100) :");
        int marks = sc.nextInt();

        grader(marks);
    }

    static void grader(int x) {
        if (x <= 100 && x > 90)
            System.out.println("Grade AA");
        else if (x <= 90 &&x > 80)
            System.out.println("Grade AB");
        else if (x <= 80 &&x > 70)
            System.out.println("Grade BB");
        else if (x <= 70 &&x > 60)
            System.out.println("Grade BC");
        else if (x <= 60 &&x > 50)
            System.out.println("Grade CD");
        else if (x <= 50 &&x > 40)
            System.out.println("Grade DD");
        else if (x > 0 && x <= 40)
            System.out.println("Fail");
        else
            System.out.println("Invalid input.");
    }
}