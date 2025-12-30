package DP;

public class Search3 {
    public static void main(String[] args) {
        int[][] num = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},


        };
        int result = sum(num);
        System.out.println(result);

    }

    public static int sum(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int[][] dp = new int[n][m];
        for (int i = 0; i <m ; i++) {
            dp[0][i]=arr[0][i];
        }
        for (int i = 1; i < n; i++) {
            for (int j = 0; j <m ; j++) {
                int up=dp[i-1][j];
                int left=(j>0)? dp[i-1][j-1]:Integer.MIN_VALUE;
                int right=(j<m-1) ? dp[i-1][j+1]:Integer.MIN_VALUE;
                dp[i][j]=arr[i][j]+Math.max(up,Math.max(left,right));


            }

        }

int max=Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            max=Math.max(max,dp[n-1][i]);

        }

return max;

    }
}
