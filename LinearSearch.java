

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] nums = {23,12,45,5,8,78};
        System.out.print("Enter the desired Number u want to search: ");
        int target = in.nextInt();
        // System.out.println(linearSearch(nums, target));
        int ans = linearSearch(nums, target);
        // System.out.println(ans);
        if(ans == -1){
            System.out.println("Desired number is not present in the Array.");
        }else{
            System.out.println("Number "+target+" is present at index: " + ans);
        }
        in.close();
    }

    static int linearSearch(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }

        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];
            if (element == target){
                return i;
            }
        }

        return -1;
    }
}
