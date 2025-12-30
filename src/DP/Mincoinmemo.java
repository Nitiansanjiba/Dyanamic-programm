package DP;

import java.util.Arrays;

public class Mincoinmemo {
    public static void main(String[] args){
        int[] num={2,4,6,3,1,6};
        int n=num.length;
        int target=7;
        int[][] dp=new int[n][target+1];
        for (int i = 0; i <n ; i++) {
            Arrays.fill(dp[i],-1);

        }
        int result = Coin(num, n - 1, target, dp);
        if (result >= (int) 1e9) {
            System.out.println("It is not possible to form the target amount.");
        } else {
            System.out.println("The minimum coins are: " + result);
        }





    }
    public static int Coin(int[] arr,int index,int target,int[][] dp){
        if(index==0){
             if(target%arr[0]==0){
                 return target/arr[0];
             }
             else{
                 return (int) 1e9;
             }
        }
        if(dp[index][target]!=-1){
            return dp[index][target];
        }
        int notake=Coin(arr,index-1,target,dp);
        int take=(int) 1e9;
        if(arr[index]<=target){
             take=1+Coin(arr,index,target-arr[index],dp);

        }

        return dp[index][target]=Math.min(notake ,take);
    }




}
