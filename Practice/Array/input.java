import java.util.Arrays;
import java.util.Scanner;

public class input{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        arr[0]=1;
        arr[1]=48;
        arr[2]=156;
        arr[3]=289;
        arr[4]=529;
        System.out.println(arr[3]);


        // // For to take input for user
        // for(int i = 0 ; i < arr.length; i++){
        //     arr[i]= sc.nextInt();
        // }

        //To print above input of array : for loop
        for(int i = 0; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

        // or for each loop
        for(int num : arr){     //for ( datatype reference_variable :(in) arr(array))
            System.out.print(num + " ");
        }

        //or by converting Array to String
        System.out.println(Arrays.toString(arr));   // ( Arrays.toString(Array Name));

        


    }
}