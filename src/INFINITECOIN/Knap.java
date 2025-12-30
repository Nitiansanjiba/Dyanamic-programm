package INFINITECOIN;

public class Knap {
    public static void main(String[] args){
        int[] value={ 3,5,2,6,7};
        int[] weight ={1,3,2,4,5};
        int wt=6;
        int n =value.length;
        int result=Search(n-1,wt,value,weight);
        System.out.println(" the weight is:"+ result);




    }
    public static int Search(int index,int capacity,int[] value,int[] weight){
        if(index==0){
            return (capacity/weight[0])*value[0];
        }
        int notake=Search(index-1,capacity,value,weight);
        int take=Integer.MIN_VALUE;
        if(weight[index]<=capacity){
            take=value[index]+Search(index,capacity-weight[index],value,weight);
        }
        return Math.max(take,notake);
    }
}
