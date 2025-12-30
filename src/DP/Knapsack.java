package DP;

public class Knapsack {
    public static void main(String[] args){
        int[] val={12,13,10,14};
        int[] wt={2,3,1,2};
        int w=5;
        int n=val.length;
        int result=Search(n-1,5,val,wt);
        System.out.println(result);



    }
    public static int Search(int index,int capacity,int[] val,int[] wt){
        if(index==0) {
            if (wt[index] <= capacity)
                return val[index];

            else
                return 0;

        }


        int notpick= Search(index-1,capacity,val,wt);
        int pick=Integer.MIN_VALUE;
        if(wt[index]<=capacity){
            pick= val[index]+Search(index-1,capacity-wt[index],val,wt);

        }
        return Math.max(pick,notpick);
    }

}
