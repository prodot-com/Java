package Array;

public class maxWealth {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{7,8,9}};
        System.out.println(maximumWealth(arr));
    }

        static int maximumWealth(int[][] accounts) {
            int wealth = 0;
            for(int i = 0; i < accounts.length; i++ ){
                int sum = 0;
                for(int j = 0; j < accounts[i].length; j++){
                    sum += accounts[i][j];
                }
//                return sum;
                if(sum > wealth){
                    wealth = sum;
                }
            }

            return wealth;
        }
}
