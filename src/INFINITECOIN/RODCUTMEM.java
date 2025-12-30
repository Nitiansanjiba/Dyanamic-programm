package INFINITECOIN;

import java.util.Arrays;

public class RODCUTMEM {
    public static void main(String[] args){
        int[] value={5,6,2,4,7};
        int[] wt={1 ,4,3,6,2};
        int n=value.length;
        int capacity=7;
        int[][] dp=new int[n+1][capacity+1];
        for (int i = 0; i <n ; i++) {
            Arrays.fill(dp[i],-1);


        }
        int result=cutting(n-1,7,value,wt,dp);
        System.out.println(" the maximum sum  cutting of piece of:"+ result);

    }
    public static int cutting(int index,int capacity,int[] value,int[] wt,int[][] dp ){
        if(index==0){
            if(wt[index]<=capacity){
             int piece= (capacity/wt[0]);
             return piece*value[0];

            }
            else
                return 0;}

            if(dp[index][capacity]!=-1){
                return dp[index][capacity];
            }
            int notcut=cutting(index-1,capacity,value,wt,dp);
            int cut=Integer.MIN_VALUE;
            if(wt[index]<=capacity) {
                cut = value[index]+cutting(index, capacity - wt[index], value, wt, dp);
            }


        dp[index][capacity]=Math.max(cut,notcut);
        return dp[index][capacity];
        }

    }

