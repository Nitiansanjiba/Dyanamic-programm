package stringclass;

public class PROBLEMLcs {
    public static void main(String[] args) {
        String n = " abcd";
        String m = "mnacb";

        String result = Clcs(n, m);
        System.out.println(" the number of the common longest character are:" + result);


    }

    public static String Clcs(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }


            }

        }
        StringBuilder longest = new StringBuilder();
        String ans="";
        StringBuilder lcs=new StringBuilder();
        int i = n, j = m;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                longest.append(s1.charAt(i - 1));
                lcs.append(s1.charAt(i - 1));
                ans+=s1.charAt(i-1);
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                ans+=s1.charAt(i-1);
                lcs.append(s1.charAt(i - 1));
                i--;

            } else {
                ans+=s1.charAt(j-1);
                lcs.append(s2.charAt(j - 1));
                j--;
            }

        }
        while(i>0){
            lcs.append(s1.charAt(i-1));
                    i--;
        }
        while(j>0){
            lcs.append(s2.charAt(j-1));
            j--;
        }


        return lcs.reverse().toString();
    }
}
