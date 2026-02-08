
import java.util.Arrays;
import java.util.Scanner;

public class Array2d {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter the Array members: ");
        
        // int[][] arr = {
        //     {1,2,3},
        //     {4,5},
        //     {7,8,9,10,11}
        // };

        // System.out.println(Arrays.toString(arr));
        int[][] arr = new int[3][3];

        for (int row = 0; row < arr.length; row++) {
            for(int col = 0; col < arr[row].length; col++){
                arr[row][col] = in.nextInt();
            }
        }

        // for (int row = 0; row < arr.length; row++) {
        //     for(int col = 0; col < arr[row].length; col++){
        //         System.out.print(arr[row][col] + " ");
        //     }
        //     System.out.println();
        // }

        for (int row = 0; row < arr.length; row++) {
            System.out.println(Arrays.toString(arr[row]));
        }


    }
}
