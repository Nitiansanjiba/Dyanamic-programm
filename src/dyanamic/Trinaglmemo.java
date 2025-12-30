package dyanamic;

import java.util.Arrays;

public class Trinaglmemo {
    public static void main(String[] args){
        int[][] num={
                {1},
                {1,2},
                {5,2,3}


        };
        int n=num.length;
        int [][] dp= new int[n][];
        for(int i=0;i<n;i++){
            dp[i]=new int[num[i].length];
            Arrays.fill(dp[i],-1);
        }
        int result=Search(num,dp,0,0);
        System.out.println(" the minimum path is :"+ result);

    }
    public static int Search(int[][] arr,int[][] dp,int i,int j){
         if(i==arr.length-1){
           return arr[i][j];

         }

         if(dp[i][j]!=-1){
             return dp[i][j];
         }
         int down=Search(arr,dp,i+1,j);
         int dig=Search(arr,dp,i+1,j+1);
         dp[i][j]=arr[i][j]+Math.min(down,dig);
         return dp[i][j];
    }
}
