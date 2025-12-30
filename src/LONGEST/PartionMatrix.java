package LONGEST;

import java.util.Arrays;

public class PartionMatrix {
    public static void main(String[] args){
        int[] num={20,30,40,50};
        int n=num.length;
      ;
        int[][] dp=new int[n][n];
       for(int[] row:dp) {
            Arrays.fill(row,-1);

        }
        int result=Search(num,1,n-1,dp);
        System.out.println(" the number of minimum operation on the chain matrix :"+ result);

    }
    public static int Search(int[] arr,int i,int j,int[][] dp){

        if(i==j){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int mini=Integer.MAX_VALUE;
        for (int k = i; k <j ; k++) {
            int steps=arr[i-1]*arr[k]*arr[j]+Search(arr,i,k,dp)+Search(arr,k+1,j,dp);
            mini=Math.min(mini,steps);

        }
        dp[i][j]=mini;
        return mini;
    }
}
