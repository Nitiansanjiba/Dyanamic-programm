package dyanamic;

import java.util.Arrays;

public class Trianglemin {
    public static void main(String[] args){
        int[][] num={
                {2},
                {1,5},
                {6,7,3},
                {8,9,1,5}
        };
       int result=Search(num,0,0);
        System.out.println(" the minimum path is:"+ result);

    }
    public static int Search(int[][] arr,int i,int j){

       if(i==arr.length-1){
           return arr[i][j];
       }
        int down=Search(arr,i+1,j);
        int dg=Search(arr,i+1,j+1);
//        arr[i][j]=Math.min(down,dg);
        return arr[i][j]+Math.min(down,dg);
    }
}
