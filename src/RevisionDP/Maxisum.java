package RevisionDP;
import java.util.*;

public class Maxisum {
    public static void main(String[] args){
        int[] nums={2,5,3,1,23,34};
        int result=Sum2(nums,nums.length-1);
        System.out.println(" the maximum sum of the arrays is:"+ result);

//        int[] dp=new int[nums.length];
//        Arrays.fill(dp,-1);
//        int result2=Sum(nums,nums.length-1,dp);
//        System.out.println(" the maximum sum is :"+ result2);
//
//        int result=MaxSum(nums,nums.length-1);
//        System.out.println(" the maximum sum is:"+ result);

    }

    public static int MaxSum(int[] arr,int index) {
        if(index<0){
            return 0;
        }
        if (index == 0){
            return arr[index];
        }
        int pick=arr[index]+MaxSum(arr,index-2);
        int notpick= MaxSum(arr,index-1);
        return Math.max(pick,notpick);

    }
    public static int Sum(int[] arr,int index, int[] dp){
        if(index<0){
            return 0;
        }
        if(index==0){
            return arr[index];
        }
        if(dp[index]!=-1){
            return dp[index];
        }
        int pick= arr[index]+Sum(arr,index-2,dp);
        int notpick=Sum(arr,index-1,dp);
        dp[index]=Math.max(pick,notpick);
        return dp[index];
    }

    public static int Sum2(int[] arr,int index){
        int[] dp=new int[index+1];
        dp[0]=arr[0];
        for (int i = 1; i <index ; i++) {
            int pick=arr[i];
            if(i>1)
                pick+=dp[i-2];
           int   notpick=dp[i-1];
           dp[i]=Math.max(pick,notpick);
//               return dp[index];


        }
        return dp[index-1];

    }
}

