package SubIncreasArr;

public class Bitcoin {
    public static void main(String[] args){
        int[] num={2,5,17,4,8,10,3};
        int result=Search(num,num.length);
        System.out.println("the longestbitcoin is:"+ result);

    }
    public static int Search(int[] arr,int n){
        int[] dp= new int[n+1];
        int[]dp1=new int[n+1];
        for (int i = 0; i <arr.length-1 ; i++) {
            for (int j = 0; j <arr.length-1 ; j++) {
                if(arr[i]>arr[j]&& dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                }

            }

        }
        for (int i =arr.length-1; i >0; i--) {
            for (int j =arr.length-1; j>0; j--) {
                if(arr[i]>arr[j] && dp1[j]+1>dp1[i]){
                    dp1[i]=dp1[i]+1;
                }


            }

        }
        int maxi=0;
        for (int i = 0; i <arr.length-1 ; i++) {
            maxi=Math.max(maxi,dp1[i]+dp[i]-1);

        }
        return maxi;
    }
}
