package stringclass;

public class Wildtabu {
    public static void main(String[] args){
        String s1="abs?nc*";
        String s2=" absandbs";
        boolean result=Search(s1,s2);
        System.out.println(result);

    }
    public static boolean Search(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        boolean[][] dp=new boolean[n+1][m+1];
         dp[0][0]=true;
        for (int i = 1; i <=n ; i++) {
            if(s1.charAt(i-1)=='*') {
                dp[i][0] = dp[i - 1][0];
            }
        }
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=m ; j++) {
                char p=s1.charAt(i-1);
                char t=s2.charAt(j-1);
                if(p==t||p=='?'){
                    dp[i][j]=dp[i-1][j-1];

                }
                else if(p=='*'){

                    dp[i][j]= dp[i-1][j]|| dp[i][j-1];
                }
                else{
                    return dp[i][j]=false;
                }

            }

        }
        return dp[n][m];
    }

        }
