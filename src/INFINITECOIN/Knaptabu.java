package INFINITECOIN;

public class Knaptabu {
    public static void  main(String[] args){
        int[] value={ 3,5,2,6,7};
        int[] weight ={1,3,2,4,5};
        int n=value.length;
        int wet=5;
        int result=Search(n,wet,value,weight);
        System.out.println("the possible sum is:"+ result);

    }
    public static int Search(int n,int capacity,int[] value,int[] weight){
        int[][] dp=new int[n][capacity+1];
        for (int i = 0; i <=n; i++) {
            if(weight[0]<=i) {
                dp[0][i] = (i / weight[0]) * value[0];
            }

        }
        for (int i = 1; i <n ; i++) {
            for (int j = 0; j <=capacity ; j++) {
                int notake=dp[i-1][j];
                int take=Integer.MIN_VALUE;
                if(weight[i]<=j){
                    take= value[i]+dp[i][j-weight[i]];
                }
                dp[i][j]=Math.max(take,notake);

            }


        }
        return dp[n-1][capacity];
    }
}
