package INFINITECOIN;

import java.util.Arrays;

public class Coinmem {
    public static void main(String[] args){
        int[] num={1,3,2};
        int number=num.length;
        int target=4;
        int[][] dp=new int[number+1][target+1];
        for (int i = 0; i <=number ; i++) {
            Arrays.fill(dp[i],-1);

        }
        int result=Search(num,number-1,target,dp);
        System.out.println("the number of possible combine are:"+result);

    }
    public static int Search(int[] arr,int n,int target,int[][] dp){
        if(n==0){
            return (target%arr[0]==0)?1:0;
        }
        if(dp[n][target]!=-1){
            return dp[n][target];
        }
        int notake=Search(arr,n-1,target,dp);
        int take=0;
        if(arr[n]<=target){
            take=Search(arr,n,target-arr[n],dp);
            
        }
        dp[n][target]=take+notake;
        return dp[n][target];
    }
}
