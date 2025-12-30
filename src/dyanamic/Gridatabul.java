package dyanamic;

public class Gridatabul {
    public static void main(String[] args){
        int[][] num={
                {1,2,3},
                {4,5,6},
                {7,8,9},
        };
        int result=Minpath(num);
        System.out.println(" the minimum path and it is sum is:"+result);

    }
    public static int Minpath(int[][] arr){
        int n=arr.length;
        int m=arr[0].length;
        int[][] dp= new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(i==0 && j==0){
                    dp[i][j]=arr[i][j];

                }
                else{
                    int up=i>0 ? dp[i-1][j]:Integer.MAX_VALUE;
                    int left=j>0? dp[i][j-1]:Integer.MAX_VALUE;
                    dp[i][j]= arr[i][j]+Math.min(up,left);

                }

            }

        }

        return dp[n-1][m-1];

    }
}
