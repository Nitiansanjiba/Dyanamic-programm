package INFINITECOIN;

import java.util.Arrays;

public class Knapmem {
    public static void main(String[] args){
        int[] value={ 3,5,2,6,7};
        int[] weight ={1,3,2,4,5};
        int n=value.length;
        int wet=6;
        int[][] dp=new int[n+1][wet+1];
        for (int i = 0; i <n ; i++) {
            Arrays.fill(dp[i],-1);

        }
        int result=Search(n-1,wet,value,weight,dp);
        System.out.println(" the weight is:"+ result);

    }
    public static int Search(int index,int capacity,int[] value,int[] wt,int[][] dp){
        if(index==0){
            return (capacity/wt[0])*value[0];
        }
        if(dp[index][capacity]!=-1){
            return dp[index][capacity];
        }
        int notake=Search(index-1,capacity,value,wt,dp);
        int take=Integer.MIN_VALUE;
        if(wt[index]<= capacity){
            take= value[index]+Search(index,capacity-wt[index],value,wt,dp);

            dp[index][capacity]=Math.max(take,notake);
        }

        return dp[index][capacity];
    }
}
