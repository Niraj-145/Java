import java.util.*;

public class Fibonnaci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n value :");
        int n = sc.nextInt();

        int first = 0;
        int second = 1;

        int count = 2;
        while (count <= n) {
            int nxt = first + second;
            System.out.print(nxt + " ");
            first = second;
            second = nxt;
            count++;
        }
    }
}
