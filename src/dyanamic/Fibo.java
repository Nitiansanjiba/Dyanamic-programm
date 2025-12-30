package dyanamic;

import java.util.Scanner;

public class Fibo {
    public static void main(String[] args){
     Scanner sc= new Scanner(System.in);
     System.out.println("enter the number:");
     int num=sc.nextInt();
     long result=fibo(num);
        System.out.println(num+ "   " + result);
    }
    public static long fibo(int n){
       if(n==0)
           return 0;
       if(n==1){
           return 1;
        }
        long[] dp= new long[n+1];
       dp[0]=0;
       dp[1]=1;
        for (int i = 2; i <=n; i++) {
            dp[i]=dp[i-1]+dp[i-2];

        }

        return dp[n];
    }
}
