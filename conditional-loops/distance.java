// Calculate Distance Between Two Points

import java.util.*;

public class distance{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter coordinates of point 1:");
        float x1 = sc.nextFloat();
        float y1 = sc.nextFloat();

        System.out.print("Enter coordinates of point 2:");
        float x2 = sc.nextFloat();
        float y2 = sc.nextFloat();

        double distance = Math.sqrt((Math.pow(x2-x1,2)+ Math.pow(y2-y1,2)));
        System.out.println("Distance between two points is :" + distance);

    } 
    
}