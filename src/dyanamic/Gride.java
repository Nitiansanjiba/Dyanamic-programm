package dyanamic;

public class Gride {
    public static void main(String[] args){
        int[][] num={
                {2,1},
                {3,66},
                {4,5},
                {6,2},
                {12,34},};
        int result=Minpath(num,num.length-1,num[0].length-1);
        System.out.println("the minimum path : " +  result);



    }
    public static int Minpath(int[][] arr,int i,int j){
        if(i<0 || j<0){
            return Integer.MAX_VALUE;
        }
        if(i==0 && j==0){
             return arr[0][0];
        }

        int up=Minpath( arr,i-1,j);
        int left=Minpath(arr,i,j-1);

         return  arr[i][j]+Math.min(up,left);
    }



}
