package stringclass;

public class Inserpali {
    public static void main(String[] args){
        String s3="abewe";
        int  result=Minsertion(s3);
        System.out.println("the number insert :"+ result);


    }
    public static int Minsertion(String s){
        String rev=new StringBuilder(s).reverse().toString();
        int lps= longest(s, rev);
        return  s.length()-lps;
    }
    public static int longest(String s1,String  s2){
        int n=s1.length();
        int[][] dp= new int[n+1][n+1];
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n ; j++) {
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }

            }

        }
        return dp[n][n];

    }
}
