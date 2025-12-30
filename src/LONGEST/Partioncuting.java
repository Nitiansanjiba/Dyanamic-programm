package LONGEST;

import java.util.Arrays;

public class Partioncuting {
    public static void main(String[] args){

        int[] num={2,4,6,8,14,19};
        int lgh=20;
        int[] arr= new int[num.length+2];
        arr[0]=0;
        arr[arr.length-1]=lgh;
        for (int i = 0; i <num.length ; i++) {
            arr[i+1]=num[i];

        }
        Arrays.sort(arr);

        int result=Search(arr,1,num.length);
        System.out.println(" the minimum cost of cutting length of tree :"+ result);

    }
    public static int Search(int[] arr,int i ,int j){
        if(i>j){
            return 0;
        } int mini=Integer.MAX_VALUE;
        for (int index =i ; index <=j ; index++) {
            int cost=arr[j+1]-arr[i-1]+Search(arr,i,index-1)+Search(arr,index+1,j);

         mini=Math.min(mini,cost);
        }
        return mini;
    }
}
