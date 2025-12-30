package SubIncreasArr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dividesubpt {
    public static void main(String[] args) {
        int[] num = {1, 4, 8, 7, 16};
        int n = num.length;
        int result = Search(num, n);
        System.out.println("The maximum number of divided elements in the given array: " + result);


    }

    public static int Search(int[] arr, int n) {
        int[][] dp = new int[n][2];
        for (int i = 0; i < n; i++) {
            dp[i][0] = 1;
            dp[i][1] = -1;

        }
        int maxlength = 0;
        int previndex = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[i] % arr[j] == 0 && dp[j][0] + 1 > dp[i][0]) {
                    dp[i][0] = dp[j][0] + 1;
                    dp[i][1] = j;

                }

            }
            if (dp[i][0] > maxlength) {
                maxlength = dp[i][0];
                previndex = i;

            }

        }
        List<Integer> pt = new ArrayList<>();
        while (previndex != -1) {
            pt.add(arr[previndex]);
            previndex = dp[previndex][1];
        }
        Collections.reverse(pt);
        System.out.println(pt);
        return maxlength;
    }
}
