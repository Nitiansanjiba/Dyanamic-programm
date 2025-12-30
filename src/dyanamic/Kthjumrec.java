package dyanamic;

import java.util.Arrays;

public class Kthjumrec {
    public static void main(String[] args){
        int[] num={ 2,6,3,1,34};
        int n=num.length;
        int k=1;
        int[] dp= new int[n];
        Arrays.fill(dp,-1);
        System.out.println(jump(n-1,num,k,dp));

    }

    public static int jump(int index,int[] height,int k,int[] dp) {
        if (index == 0) {
            return 0;
        }
        if(dp[index]!=-1){
            return dp[index];
        }

        int ministp = Integer.MAX_VALUE;
            for (int i = 1; i <=k; i++) {
                if(index-i>=0){
                    int jumpo=jump(index-i,height,k,dp)+Math.abs(height[index]- height[index-i]);
                   ministp=Math.min(ministp,jumpo);
            }
        }
        return dp[index]=ministp;
    }



    }

