
import java.util.Arrays;

// public class Array {
//     public static void main(String[] args) {
        
//         // int[] rnos = new int[5];
//         int[] rnos = {14, 52, 8, 4, 10};

//         for (int i = 0; i < rnos.length; i++) {
//             System.out.println(rnos[i]);
//         }

//     }
// }


public class Array{
    public static void main(String[] args) {
        int[] arr = {14, 54, 5, 12};

        System.out.println(Arrays.toString(arr));
        changeArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void changeArray(int[] arr){
        arr[0] = 99;
    }
}