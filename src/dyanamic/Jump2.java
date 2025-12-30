package dyanamic;

public class Jump2 {
    public static void main(String[] args){
        int[] nums={2,3,1,5,7,4,90,67};
        int n= nums.length;
        int[] dp=new int[n];
        for (int i = 0; i <n ; i++)
            dp[i]=-1;
        int ans=frogjump(n-1,nums,dp);
        System.out.println("minimum energy "+ ans);


    }
    public static int frogjump(int index,int [] height,int[] dp){
        if(index==0){
            return 0;
        }
        int fs=frogjump(index-1,height,dp)+Math.abs(height[index]-height[index-1]);
        int sc=Integer.MAX_VALUE;
        if(index>1){
             sc=frogjump(index-2,height,dp)+Math.abs(height[index]-height[index-2]);
        }
        return dp[index]= Math.min(fs,sc);
    }
}
