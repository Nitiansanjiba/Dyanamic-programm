package SubIncreasArr;

public class Dividesub {
    public static void main(String[] args){
        int[] num={1,4,8,7,16};
        int n=num.length;
        int result=Search(num,n);
        System.out.println(" the maximum number of divided on the given array: "+ result);

    }
    public static int Search(int[] arr,int n){
        int[] dp =new int[n+1];
        for (int i = 0; i <n ; i++) {
            dp[i]=1;


        }
        for (int i = 1; i <n ; i++) {
            for (int j = 0; j < i; j++) {

                if(arr[i]%arr[j]==0 ){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }


            }

        }
        int maxlength=0;
        for (int i = 0; i < n; i++) {
            maxlength=Math.max(maxlength,dp[i]);

        }
        return maxlength;
    }
}
