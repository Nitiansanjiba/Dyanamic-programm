package Stock;

public class Stocksellingtabu {
    public static void main(String[] args){
        int[] num={ 3,8,5,1,6};
        int result=Search(num);
        System.out.println(" the maximum profit of the stock is:"+ result);

    }
    public static int Search(int[] price){
        int n=price.length;
        int[][] dp= new int[n][2];
        dp[0][0]=0;
        dp[0][1]=-price[0];

        for (int i = 1; i <n ; i++) {
            dp[i][0]=Math.max(dp[i-1][0],dp[i-1][0]+ price[i]);
            dp[i][1]=Math.max(dp[i-1][1],dp[i-1][0]-price[i]);

            }


     return dp[n-1][0];

    }
}
