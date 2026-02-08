public class minNum {
    public static void main(String[] args) {
        int[] arr = {12, 4 , 20 , 45, 400};
        System.out.println(minimum(arr));
    }
    static int minimum(int[] arr){
        int minimumNum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] < minimumNum){
                minimumNum = arr[i];
            }
        }
        return minimumNum;
    }
}
