package stringclass;

import java.util.Arrays;

public class Wildmem {
    public static void main(String[] args) {
        String s1 = "ab*cd?as";
        String s2 = "abce";
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        boolean result = Search(s1, s2, n - 1, m - 1, dp);
        System.out.println("Wildcard match: " + result);

    }
    public static boolean Search(String s1,String s2,int i ,int j,int[][] dp){
        if(i<0 && j<0)
            return true;
        if(i<0 && j>=0)
            return false;
        if(j>0){
            for (int k = 0; k <i ; k++) {
                if(s1.charAt(k)!='*')
                    return false;

            }
            return true;
        }
        if(dp[i][j]!=-1)
            return dp[i][j]==1;
        boolean ans;
        if(s1.charAt(i)==s2.charAt(j)||s1.charAt(i)=='?'){
            ans=Search(s1,s2,i-1,j-1,dp);
        }
        else if(s1.charAt(i)=='*'){
            ans=Search(s1,s2,i-1,j ,dp) || Search(s1,s2,i,j-1,dp);

        }
        else{
            return false;
        }
        dp[i][j]= ans ? 1:0;
        return ans;

    }


}
