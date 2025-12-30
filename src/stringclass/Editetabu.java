package stringclass;

public class Editetabu {
    public static void main(String[] args){
        String s1=" horse";
        String s2=" rse";
        int result=Search(s1,s2);
        System.out.println(" the number of formation of the:"+ result);

    }
    public static int Search(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1];
        for (int i = 0; i<=n ; i++) {
            dp[i][0]=i;
            for (int j = 0; j<=m ; j++) {
                dp[0][j]=j;

            }

        }


        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=m ; j++) {

                if(s1.charAt(i-1)==s2.charAt(j-1)){
                     dp[i][j]=dp[i-1][j-1];
                }
                else{
                    int insert=dp[i-1][j];
                    int delete=dp[i][j-1];
                    int replace=dp[i-1][j-1];
                    dp[i][j]=1+Math.min(insert,Math.min(delete,replace));
                }

            }


        }
        return dp[n][m];
    }
}
