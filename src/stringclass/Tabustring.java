package stringclass;

public class Tabustring {
    public static void main(String[] args){
        String st=" anbc";
        String str=" adbc";
        int n=st.length();
        int m=str.length();
        int result=Count(n,m,st.toCharArray(),str.toCharArray());
        System.out.println(" the longest string is:"+ result);

    }
    public static int Count( int n,int m, char[] st,char[] str){
        int[][] dp=new int[n+1][m+1];
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=m ; j++) {
                if(st[i-1]==str[j-1]){
                    dp[i][j]=1+dp[i-1][j];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }

            }

        }


        return dp[n][m];
    }
}
