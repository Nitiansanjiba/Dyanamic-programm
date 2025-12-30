package NOTGRIDE;

public class Counttabu {
    public static void main(String[] args){
        int[] num={1,2,4,3};
        int n=num.length;
        int sum=3;
        int result=Search(num,n,sum);
        System.out.println(" the count is :"+result);

    }
    public static int Search(int[] arr,int index,int sum){
        int[][] dp=new int[index][sum+1];
          if(arr[0]==0){
              dp[0][0]=2;}
          else {
              dp[0][0]=1;
              if(arr[0]<=sum) {
                  dp[0][arr[0]] = 1;
              }
          }

            for (int i = 1; i <index ; i++) {
                for (int j = 0; j <=sum ; j++) {
                    int notpick=dp[i-1][j];
                    int pick=0;
                    if(arr[i]<=j){
                         pick=dp[i-1][j-arr[i]];

//                        dp[i][j]=pick+notpick;
                    }
                    dp[i][j]=pick+notpick;
                }

            }
            return dp[index-1][sum];
        }
//        return dp[index-1][sum];
    }

