package NOTGRIDE;

import java.util.Arrays;

public class Countsubm {
    public static void main(String[] args){
        int[] num={1,2,4,3};
        int n=num.length;
      int target=3;
        int[][] dp=new int[n][target+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int result=search(num,n-1,n-1,dp);

        System.out.println(" the count of sum is:"+ result);


    }
    public static int search(int[] arr,int index,int sum, int[][] dp){
        if(index==0){
            if(sum==0 && arr[0]==0)
                return 2;

            if(sum==0 || sum==arr[0])
                 return 1;
                 return 0;

        }
        if(dp[index][sum]!=-1){
            return dp[index][sum];
        }
        int notpick=search(arr,index-1,sum,dp);
        int pick=0;
        if(arr[index]<=sum){
            pick=search(arr,index-1,sum-arr[index],dp);



        }
        dp[index][sum]=pick+notpick;
        return dp[index][sum];
    }
}
