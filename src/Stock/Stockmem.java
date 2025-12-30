package Stock;

import java.util.Arrays;

public class Stockmem {
    public static void main(String[] args){
        int[] nums={9,2,5,1};
        int n=nums.length;
        int m=nums.length;

        int[][] dp=new int[n][m];
        for (int i = 0; i <n ; i++) {
            Arrays.fill(dp[i],-1);

        }
        int result=Search(nums,0,1,dp);
        System.out.println(" the maximum profit is:"+ result);

    }
    public static int Search(int[] price,int index,int buy,int[][] dp){
        if(index==price.length){
            return 0;
        }
        if(dp[index][buy]!=-1){
            return dp[index][buy];
        }
        int profit=0;
        if(buy==1){
            profit=Math.max(-price[index]+Search(price,index+1,0,dp),Search(price,index+1,1,dp));
            dp[index][buy]=profit;
        }
        else{
            profit=Math.max(price[index]+Search(price,index+1,1,dp),Search(price,index+1,0,dp));
        dp[index][buy]=profit;
        }
        return dp[index][buy];
    }
}
