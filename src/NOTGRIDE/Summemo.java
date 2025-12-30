package NOTGRIDE;

import java.util.Arrays;

public class Summemo {
    public static void main(String[] args) {
        int[] num = {1, 2, 4, 6, 3};
        int n = num.length;
        int target=5;
        int[][] dp = new int[target+1][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        boolean result = search(num,target, n - 1, dp);
        System.out.println(result);

    }

    public static boolean search(int[] arr, int target, int index, int[][] dp) {
        if (target == 0)
            return true;
        if (index == 0)
            return arr[0] == target;
        if (dp[target][index] != -1) {
            return dp[target][index] == 1;
        }
            boolean notake = search(arr,target, index-1, dp);
            boolean take = false;
            if (target >= arr[index]) {
                take = search(arr, target- arr[index], target - 1, dp);

            }
            dp[target][index] = (notake || take) ? 1 : 0;
            return notake || take;
        }


    }




