package dyanamic;

public class Maxsumtab {
    public static void main(String[] args){
        int[] nums={1,4,2,5};
        int ans=Sum(nums);
        System.out.println(ans);

    }
    public static int Sum(int[] arr){
        int n=arr.length;
        if(n<1){
            return 0;
        }
        int[] dp= new int[n];
        dp[0]=arr[0];
        dp[1]=Math.max(arr[0],arr[1]);
        for (int i = 2; i <arr.length ; i++) {
            int pick=arr[i]+arr[i-2];
            int notpick=0+arr[i-1];
            dp[i]=Math.max(pick,notpick);


        }
        return dp[n-1];
    }
}
