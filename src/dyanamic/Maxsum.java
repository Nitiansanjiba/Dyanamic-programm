package dyanamic;

import java.util.Arrays;

public class Maxsum {
    public static void main(String[] args){
        int[] num={1,3,2,5};
        int n=num.length;
        int[] dp= new int[n];
        Arrays.fill(dp,-1);
        int num1=Sum(n-1,num,dp);

            System.out.println(num1);


    }
    public static int Sum(int index,int[] height,int [] dp){
        if(index<0){
            return 0;
        }
        if(dp[index]!=-1){
            return dp[index];
        }
        int pick=height[index]+Sum(index-2,height,dp);
        int notpick=0+Sum(index-1,height,dp);
        return dp[index]=Math.max(pick,notpick);
    }
}
