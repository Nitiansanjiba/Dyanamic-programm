package stringclass;

public class TabString {
    public static void main(String[] args){
        String s3=" ansns";
        String s4=" ans";
        int result=Search(s3,s4);
        System.out.println(" the number way form ans is:"+ result);



    }
    public static int Search(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        int[][]  dp= new int[n+1][m+1];
        for (int i = 0; i <n ; i++) {
             dp[i][0]=1;

        }
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=m; j++) {

                    if(s1.charAt(i-1)==s2.charAt(j-1)){
                        dp[i][j]=dp[i-1][j-1]+dp[i-1][j];
                    }
                    else{
                        dp[i][j]=dp[i-1][j];
                    }

            }

        }
        return dp[n][m];

    }
}
