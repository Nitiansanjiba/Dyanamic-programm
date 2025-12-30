package dyanamic;

import java.util.Arrays;

public class MinPath {
    public static void main(String[] args){
        int[][] num={
                {1,2,3},
                {4,5,6},
                {12,3,4},
                {1,4,2},


        };

        int n=num.length;
        int m=num[0].length;
        int[][] dp= new int[n][m];
        for(int[] row: dp){
        Arrays.fill(row,-1);}
        int result=minpath(num,n-1,m-1,dp);
        System.out.println(" the minimum path is: "+ result);
    }
    public static int minpath(int[][] arr,int i,int j,int[][] dp){
//       dp[i][j]=arr[i][j];
        if(i==0 && j==0){
             return arr[0][0];

        }
        if(i<0 || j<0){
             return Integer.MAX_VALUE;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int up=minpath(arr,i-1,j,dp);
        int left=minpath(arr,i,j-1,dp);


         dp[i][j]=arr[i][j]+ Math.min(up,left);

        return dp[i][j];
    }
}
