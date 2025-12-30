package DP;

public class KNAPACKTA {
    public static void main(String[] args){
        int[] val={24,34,25,23};
        int[] wt={2,4,3,2};
        int n=val.length;
        int weight=6;
        int result=Search(n,weight,wt,val);
        System.out.println(result);


    }
    public  static int Search(int n,int capacity,int[] wt,int[] val){
        int[][] dp=new int[n][capacity+1];
        for (int i = 0; i <=capacity ; i++) {
            if(wt[0]<=i){
                 dp[0][i]=val[0];
            }

        }
        for (int i = 1; i < n; i++) {
            for (int j = 0; j <=capacity; j++) {
                int notpick=dp[i-1][j];
                int pick=Integer.MIN_VALUE;
                if(wt[i]<=j){
                    pick=val[i]+dp[i-1][j-wt[i]];
                }
                dp[i][j]=Math.max(pick,notpick);

            }

        }
        return dp[n-1][capacity];

    }

}
