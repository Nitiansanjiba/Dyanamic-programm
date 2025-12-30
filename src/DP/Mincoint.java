package DP;

public class Mincoint   {
    public static void main(String[] args){
        int[] num={2,4,1,3,6};
        int n=num.length-1;
        int target=8;
        int result=Coin(num,n,target);
        if(result>=(int)1e9){
            System.out.println(" the there is no such sum :");
        }else {
            System.out.println(" the minimum coin sum is:" + result);
        }// this problem is give the infinite coin present on the arrays so i used the int 1e9 which is very large number
    }
    public static int Coin(int[] arr,int index,int target){
        int[][] dp=new int[arr.length][target+1];

        for (int i = 0; i <=target ; i++) {
            if (i % arr[0] == 0)
                dp[0][i] = i / arr[0];
            else
                dp[0][i] = (int) 1e9;
        }




        for (int i = 1; i <=index ; i++) {
            for (int j = 0; j <=target ; j++) {
                int notake=dp[i-1][j];
                int take=(int) 1e9;
                if(arr[i]<=j){
                    take=1+dp[i][j-arr[i]];
                }
                dp[i][j]=Math.min(take,notake);

            }

        }
        return dp[index][target];
    }
}
