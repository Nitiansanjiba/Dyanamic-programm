package dyanamic;

import java.util.Arrays;

public class Tabulationjumpk {
    public static void main(String[] args){
        int[] num={2,7,4,79,24,1,4,5};
        int n=num.length;
           int k=2;
        System.out.println(jump(n,num));
    }
    public static int jump(int n,int[] height){
        int[] dp= new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0]=0;
        for (int i = 1; i < n; i++) {
            int miniStp=Integer.MAX_VALUE;
            for (int j = 1; j <n ; j++) {
                if(i-j>=0){
                    int jump1=dp[i-j]+Math.abs(height[i]-height[i-j]);
                    dp[i]=Math.min(miniStp,jump1);
                }


            }

        }
        return dp[n-1];
    }
}
