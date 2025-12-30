package INFINITECOIN;

public class RODCUTT {
    public static void main(String[] args){
        int[] value={4,6,1,7,2,8};
        int[] wt={2,1,3,5,4,7};
        int n=value.length;
        int weight=5;
        int result=cutting(n,5,value,wt);
        System.out.println(" the maximum cutting of tree pieces:"+ result);

    }

    public static int cutting(int n,int capacity,int[] value,int[] wt){
        int[][] dp=new int[n][capacity+1];
        for (int i = 0; i <n ; i++) {
            dp[0][i]=(i/wt[0])*value[0];

        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j <=capacity ; j++) {
                int notcut=dp[i-1][j];
                int cut=Integer.MIN_VALUE;
                if(wt[i]<=j){
                    cut= value[i]+dp[i][j-wt[i]];
                }
                dp[i][j]=Math.max(notcut,cut);
            }

        }
        return dp[n-1][capacity];
    }
}
