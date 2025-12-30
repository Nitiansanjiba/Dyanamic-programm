package INFINITECOIN;

public class COIN {
    public static void main(String[] args){
        int[] num={3,3,2};
        int number=num.length;
        int target=10;
        int result=Search(num,number-1,target);
        System.out.println(" the number of possible of target is:"+ result);

    }
    public static int Search(int[] arr,int n,int target){
        if(n==0){
           return (target%arr[0]==0) ?1:0;



        }
        int notake=Search(arr,n-1,target);
        int take=0;
        if(arr[n]<=target){
            take=Search(arr,n,target-arr[n]);


        }
        return take+notake;
    }
}
