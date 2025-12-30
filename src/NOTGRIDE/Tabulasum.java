package NOTGRIDE;

public class Tabulasum {
    public static void main(String[] args){
        int[] arr = {1, 2, 4, 6, 3};
        int n = arr.length;
        int target = 5;

        boolean result = Search(arr, n, target);
        System.out.println(result);

    }

    public static boolean Search(int[] arr,int n,int target) {

        boolean [][] dp= new boolean[n][target+1];
        for (int i = 0; i <n ; i++) {
            dp[0][i]=true;

        }
        if(arr[0]<=target){
             dp[0][arr[0]]=true;
        }
        for (int i = 1; i <n ; i++) {
            for (int j = 1; j <=target ; j++) {
                boolean notake=dp[i-1][j];
                boolean take=false;
                if(j>=arr[i]){
                    take=dp[i-1][j-arr[i]];
                }

         dp[i][j]=notake|| take;

            }

        }

return dp[n-1][target];
    }
}
