package dyanamic;

public class Gridememo {
    public static void main(String[] args){
        int[][] num={{23,34,4},
                {12,23,3},
                {1,2,6},
                {3,4,7},

        };
        int n=num.length;
        int m=num[0].length;
        int[][] dp= new int[n][m];
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m; j++) {
                dp[i][j]=-1;

            }

        }
        int result=Minpath(num,n-1,m-1,dp);
        System.out.println(" the minimum path is :"+ result);



    }
    public static int Minpath( int[][] arr,int i,int j,int[][] dp){
        if(i<0 ||j<0){
            return Integer.MAX_VALUE;

        }
        if(i==0 && j==0){
            return arr[0][0];

        }
        if(dp[i][j]!=-1){
             return dp[i][j];
        }
         int up=Minpath(arr,i-1,j,dp);
        int left=Minpath(arr,i,j-1,dp);
        dp[i][j]= arr[i][j]+Math.min(up,left);
         return dp[i][j];






    }

}
