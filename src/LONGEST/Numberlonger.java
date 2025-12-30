package LONGEST;

import java.util.Arrays;

public class Numberlonger {
    public static void main(String[] args){
        int[] num={1,3,5,4,7};
//        int result=Search(num);
        System.out.println(" the length of given arrays:"+Search(num));

    }
    public static int Search(int[] arr){
        int n=arr.length;
        if(n==0)
            return 0;

        int[] dp=new int[n];
        int[] cnt=new int[n];
        Arrays.fill(dp,1);
        int maxlength =1;
        for (int i = 0; i <n ; i++) {
            dp[i]=1;
            for (int j = 0; j <i ; j++) {
                if(arr[i]>arr[j] && dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                    cnt[i]=cnt[j];
                }
                else if(arr[i]>arr[j] && 1+dp[j]==dp[i]){
                    cnt[i]+=cnt[j]+1;

                }

            }
            if(dp[i]>maxlength){
                maxlength=dp[i];
            }

        }

        return maxlength;
    }
}
