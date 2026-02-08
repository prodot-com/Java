
import java.util.Arrays;

public class searchIn2d {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,6},
            {14,45,7},
            {10,8, 9}
        };

        int target = 9;

        int[] ans = search(arr, target);
        System.out.println(Arrays.toString(ans));
    }

    static int[] search(int[][] arr, int target){
        if(arr.length == 0){
            return new int[]{-1, -1};
        }

        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr.length; col++) {
                if(arr[row][col] == target){
                    return new int[]{row, col};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
