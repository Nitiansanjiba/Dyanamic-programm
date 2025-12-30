package SubIncreasArr;

public class Subtabu {
    public static void main(String[] args) {
        int[] num = {5, 3, 27, 6, 8};
        int n = num.length;
        int result = Search(num,n);
        System.out.println(" the length of lis :"+result);


    }

    public static int Search(int[] arr,int n) {
        int[] dp = new int[n];
        for ( int i = 0; i <n ; i++) {
            dp[i]=1;

        }
        for (int i = 1; i <n ; i++) {
            for (int j = 0; j <i ; j++) {
                if(arr[j]<arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }

            }

        }
        int maxlength=0;
        for (int i = 0; i <n ; i++) {
            maxlength=Math.max(maxlength,dp[i]);
            
        }
           return maxlength;

        }
    }

