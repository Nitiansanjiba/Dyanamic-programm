package stringclass;

import java.util.Arrays;

public class Memocountst {
    public static void main(String[] args){
        String s3=" ansns";
        String s4=" ans";
        int n=s3.length();
        int m=s4.length();
        int[][] dp=new int[n][m];
        for (int i = 0; i <n ; i++) {
            Arrays.fill(dp[i],-1);

        }
        int result=Search(s3,s4,n-1,m-1,dp);
        System.out.println(" the number of ans form: " + result);


    }
    public static int Search(String s1,String s2,int i,int j,int[][] dp){
        if(j<0)
            return 1;
        if(i<0)
            return 0;
        if(dp[i][j]!=-1)
            return dp[i][j];
        if(s1.charAt(i)==s2.charAt(j)){
             dp[i][j]= Search(s1,s2,i-1,j-1,dp)+ Search(s1,s2,i-1,j,dp);
        }
        else{
            dp[i][j]= Search(s1,s2,i-1,j,dp);
        }
        return dp[i][j];
    }
}
