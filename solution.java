import java.util.Arrays;
public class solution {
    public static void main(String[] args) {
        int[] arr = {3,2,4};
        int target = 6;
        int[] ans = twoSum(arr, target);
        System.out.println(Arrays.toString(ans));
    }




    static  int[] twoSum(int[] nums, int target) {
        for(int i= 0; i < nums.length; i++){
            for(int j=i+1; j < nums.length; j++){
                if(nums[i] + nums[j] == target){
                    System.out.println("i"+nums[i]);
                    System.out.println("j"+nums[j]);
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}