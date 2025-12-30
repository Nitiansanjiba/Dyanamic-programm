package DP;

import java.util.Arrays;

import static DP.Gride.maxsum;

public class Gridememo {
    public static int cherypicking(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int[][][] dp = new int[r][c][c];
        for (int[][] layer : dp) {
            for (int[] row : layer) {
                Arrays.fill(row, -1);
            }
//            return maxsum(grid, 0, 0, c - 1, r, c, dp);
        }

        return maxsum(grid, 0, 0, c - 1, r, c, dp);
    }

    public static int maxsum( int[][] arr,int i,int j,int j2,int r,int c,int [][][] dp){

        if(j<0 || j>=c|| j2< 0||j2>=c ){
            return Integer.MIN_VALUE;
        }
        if(i==r-1)
            if(j==j2)
                return arr[i][j];

            else
                return arr[i][j]+arr[i][j2];


            if(dp[i][j][j2]!=-1){
                return dp[i][j][j2];
            }
             int max=Integer.MIN_VALUE;
            for(int dj1=-1;dj1<=1;dj1++){
                for(int dj2=-1; dj2<=1;dj2++){
                    int next=maxsum(arr,i+1,j+dj1,j2+dj2,r,c,dp);
                    int value=(j==j2)? arr[i][j]:arr[i][j]+arr[i][j2];
                    if(next!= Integer.MIN_VALUE) {
                        max = Math.max(max, next + value);
                        dp[i][j][j2]=max;
                    }
                }
            }
//            dp[i][j][j2]=max;
            return max;
        }

        public static void main(String[] args){
            int[][] grid = {
                    {2, 4, 7},
                    {4, 7, 2},
                    {23, 5, 87}
            };
            int result=cherypicking(grid);
            System.out.println(" the maximum path is:"+ result);
        }

    }


