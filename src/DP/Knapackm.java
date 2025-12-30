package DP;

import java.util.Arrays;

public class Knapackm {
    public static void main(String[] args){
        int[] val={2,4,60};
        int[] wt={1,2,3};
        int n=val.length;
        int w=5;
        int[][] dp=new int[n][w+1];
        for (int i = 0; i <n ; i++) {
            Arrays.fill(dp[i],-1);

        }

        int result=Search(n-1,5,val,wt,dp);
        System.out.println(result);

    }
    public static int Search(int index,int capacity,int[] val,int[] wt,int[][]dp){
        if(index==0){
            if(wt[index]<=capacity)
                return val[index];
            else
                return 0;
        }
        if(dp[index][capacity]!=-1) {
            return dp[index][capacity];
        }
        int notpick=Search(index-1,capacity,val,wt,dp);
        int pick=Integer.MIN_VALUE;
        if(wt[index]<=capacity){
            pick=val[index]+Search(index-1,capacity-wt[index],val,wt,dp);
            dp[index][capacity]=Math.max(notpick,pick);
        }
//        dp[index][capacity]=Math.max(notpick,pick);
        return dp[index][capacity];
    }

}
