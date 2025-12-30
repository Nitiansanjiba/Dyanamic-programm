package stringclass;

import java.util.Arrays;

public class Memstring {
    public static void main(String[] args){
        String st=" ancd" ;
        String str=" ecda";
        int n=st.length();
        int m=str.length();
        int[][] dp=new int[n+1][m+1];
        for (int i = 0; i <=n ; i++) {
            for (int j = 0; j <=m ; j++) {
                Arrays.fill(dp[i],-1);

            }

        }
        int result=Count(st.toCharArray(),str.toCharArray(),n-1,m-1,dp);
        System.out.println(" the longest length of String :"+ result);


    }
    public static int Count(char[] st,char[] str,int i ,int j,int[][] dp){
        if(i<0 || j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(st[i]==str[j]){
            dp[i][j]=1+ Count(st,str,i-1,j-1,dp);
        }
        else{
            dp[i][j]= Math.max( Count(st,str,i-1,j,dp),Count(st,str,i,j-1,dp));
        }

        return dp[i][j];
    }
}


