package DP;

public class Search2 {
    public static void main(String[] args){
        int[][] num={
                {1,2,3},
                {4,5,6},
                {7,8,9},


        };
        int n=num.length;
        int m=num[0].length;
        int[][] dp=new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <m ; j++) {
                dp[i][j]=-1;

            }

        }
        int max=Integer.MIN_VALUE;
        for (int i = 0; i <m ; i++) {
            max=Math.max(max,sum(num,n-1,i,dp));


        }
        System.out.println("the maximum sum is:"+ max);



    }
    public static int sum(int[][] arr,int i,int j,int [][] dp){
        int n=arr.length;
        int m=arr[0].length;
        if(j<0 || j>=m) {
            return Integer.MIN_VALUE;
        }
        if(i==0){
             return arr[i][j];}

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int up=arr[i][j]+sum(arr,i-1,j,dp);
        int left=arr[i][j]+sum(arr,i-1,j-1,dp);
        int right= arr[i][j]+sum(arr ,i-1,j+1,dp);
        dp[i][j]= arr[i][j]+Math.max(up,Math.max(left,right));
         return dp[i][j];

    }

}
