package dyanamic;

public class Tritabul {
    public static void main(String[] args){
        int[][] num={
                {1},
                {1,2},
                {1,2,3},
                {7,2,3,4}
        };
        int result=minPath(num);
        System.out.println(" the minimum path in the triangle is: "+ result);

    }
    public static int minPath(int[][] Triangle){
        int n=Triangle.length;
        int[] dp=new int[n];
        for (int i = 0; i <Triangle[n-1].length ; i++) {
            dp[i]=Triangle[n-1][i];

        }
        for (int i = n-2; i >=0; i--) {
            int[] temp= new int[Triangle[i].length];
            for (int j = 0; j <Triangle[i].length ; j++) {
                int down=dp[j];
                int diagonal=dp[j+1];
                temp[j]=Triangle[i][j]+Math.min(down,diagonal);


            }
            dp=temp;

        }
        return dp[0];
    }
}
