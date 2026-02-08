package Array;

public class EvenNumber {
    public static void main(String[] args) {
        int[] arr = {12,345,2,6,7896};
        System.out.println(findNumbers(arr));
    }

    static int findNumbers(int[] nums) {
        int evenNums = 0;
        for (int i = 0; i < nums.length; i++) {
            if(even(length(nums[i]))){
                evenNums++;
            }
        }
        return evenNums;
    }

    static boolean even(int num) {
        if(num % 2 ==0){
            return true;
        }
        return false;
    }

    static int length(int nums){
        int n = 0;
        while(nums>0){
           nums = nums /10;
           n++;
        }
        return n;
    }
}
