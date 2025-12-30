package stringclass;

public class resub {
    public static void main(String[] args){
        int[] num={2,4,1,5};
        int n=num.length;
        int target=7;
        boolean result= subset( num,n,target);
        System.out.println(result);


    }
    public static boolean subset(int[] arr,int n,int target){
        boolean [][] dp= new boolean[n+1][target+1];
        for (int i = 0; i <=n ; i++) {
            dp[i][0]= true;

        }
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=target; j++) {
                boolean notmatch=dp[i-1][j];
                boolean match=false;
                if(arr[i-1]<=j){
                    match=dp[i-1][j-arr[i-1]];
                }
                dp[i][j]=match || notmatch;

            }

        }
        return dp[n][target];
    }
}
