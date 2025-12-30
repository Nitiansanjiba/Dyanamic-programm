package DP;

import java.util.Arrays;

public class Gride {
    public static void main(String[] args){
        int[][] num={
                {2,4,7},
                {4,7,2},
                {23,5,87},
        };
        int n=num.length;
        int m=num[0].length;

        int result=maxsum(num,0,0,m-1,n,m);
        System.out.println(" the maximum picking cherry is:"+ result);





    }
    public static int maxsum(int[][] arr,int i,int j,int j2,int r,int c){
        if(j<0 || j2<0 || j>=c ||j2>=c){
            return Integer.MIN_VALUE;
        }
        if(i==r-1) {
            if (j == j2)
                return arr[i][j];
            else
                return arr[i][j] + arr[i][j2];
        }
            int maxi=Integer.MIN_VALUE;
            for(int dj1=-1;dj1<=+1;dj1++){
                 for(int dj2=-1;dj2<=+1;dj2++){
                   int next=maxsum( arr,i+1,j+dj1,j2+dj2,r,c);

                     int value=(j==j2) ?arr[i][j]:arr[i][j]+arr[i][j2];
                     maxi=Math.max(maxi,next+value);

                 }
            }
            return maxi;
        }

    }

