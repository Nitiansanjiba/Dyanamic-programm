package stringclass;

import java.util.Arrays;

public class Editedmem {
    public static void main(String[] args){
        String s1=" horse";
        String s2=" rse";
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n][m];
        for (int i = 0; i <n ; i++) {
            Arrays.fill(dp[i],-1);

        }
        int result=Search(s1,s2,n-1,m-1,dp);
        System.out.println("the number of possible form :"+ result);

    }
    public static int Search(String s1,String s2,int i,int j,int[][] dp){
        if(j<0)
            return i+1;
        if(i<0)
            return j+1;
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j]=Search(s1,s2,i-1,j-1,dp);
        }else{
            int insert= Search(s1,s2,i-1,j,dp);
            int delete=Search(s1,s2,i,j-1,dp);
            int replace=Search(s1,s2,i-1,j-1,dp);
             dp[i][j]=1+Math.min(insert,Math.min(delete,replace));
        }
        return dp[i][j];
    }
}
