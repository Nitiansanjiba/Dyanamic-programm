package DP;

import java.util.Arrays;

public class Search {
    public static void main(String[] args){
        int[][] num={
                {1,2,3,4},
                {5,6,7,8},
                {12,13,14,10},
        };
        int n=num.length;
        int m=num[0].length;
        int max=Integer.MIN_VALUE;
        for (int i = 0; i <m ; i++) {
           max=Math.max(max,Maxsum(num,n-1,i));

        }

        System.out.println(" the maximum sum is :"+ max);


    }
    public static int Maxsum(int[][] arr,int i,int j){
        int n=arr.length;
        int m=arr[0].length;
        if(i<0 || j<0 || j>=m){
             return 0;
        }
        if(i==0 ){
            return arr[i][j];
        }
        int up=arr[i][j]+Maxsum(arr,i-1,j);
        int left=arr[i][j]+Maxsum(arr,i-1,j-1);
        int right=Maxsum(arr ,i-1,j+1);

         return arr[i][j]+Math.max(up,Math.max(left,right));
    }
}
