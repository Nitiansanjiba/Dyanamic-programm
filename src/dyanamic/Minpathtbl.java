package dyanamic;

public class Minpathtbl {
    public static void main(String[] args){
        int[][] num={
                {4,3,6},
                {1,3,2},
                {6,8,90},
                {5,6,1},
                {1,3,2}

        };
        int result=Search(num);
        System.out.println("minimum path is:    " +result);

    }
    public static int Search(int[][] arr){
        int n=arr.length;
        int m= arr[0].length;
        int [][] dp= new int[n][m];

        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
                if(i==0 && j==0){
                    dp[i][j]=arr[i][j];

                }
                else {
                    int up = i > 0 ? dp[i - 1][j] : Integer.MAX_VALUE;
                    int left = j > 0 ? dp[i][j-1] : Integer.MAX_VALUE;
                    dp[i][j] = arr[i][j] + Math.min(up, left);
                }

            }

        }
        return dp[n-1][m-1];
    }
}
