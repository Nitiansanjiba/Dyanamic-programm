package INFINITECOIN;

public class Cointabu {
    public static void main(String[] args){
        int[] num={1,3,2};
        int n=num.length;
        int target=4;
        int result=Search(num,n,target);
        System.out.println(" the number of ways form target :"+ result);

    }
    public static int Search(int[] arr,int n,int target){
        int[][] dp=new int[n+1][target+1];
        
        for (int i = 0; i < n; i++) {
            dp[i][0]=1;

        }
        for (int i = 0; i <=n; i++) {
            if(i%arr[0]==0){
                dp[0][i]=1;
            }

        }
        for (int i = 1; i <n; i++) {
            for (int j = 0; j <=target; j++) {

                int notake=dp[i-1][j];
                int take=0;
                if(arr[i]<=j){
                    take=dp[i][j-arr[i]];
                }
                dp[i][j]=take+notake;
            }

        }
        return dp[n-1][target];
    }
}
