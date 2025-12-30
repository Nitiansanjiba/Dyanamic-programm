package SubIncreasArr;
 import java.util.Arrays;

public class Memsubseuq {
    public static void main(String[] args){
        int[] num={6,4,2,9,12,7,14};
        int n=num.length;
        int[][] dp =new int[n][n+1];
        for (int i = 0; i <n; i++) {
            Arrays.fill(dp[i],-1);

        }

        int result=Search(num,0,-1,dp);
        System.out.println(" the subsequence is:"+ result);

    }
    public static int Search(int[] arr,int index,int previndex,int[][] dp){
        if(arr.length==index){
            return 0;
        }
       if(dp[index][previndex+1]!=-1){
           return dp[index][previndex+1];
       }
       int notTake=Search(arr,index+1,previndex,dp);
       int take=0;
       if(previndex==-1 || arr[index]>arr[previndex+1]){
           take=1+Search(arr,index+1,index,dp);


       }
       dp[index][previndex+1]=Math.max(take,notTake);
       return dp[index][previndex+1];
    }
}
