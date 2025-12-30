package NOTGRIDE;

public class CountSub {
    public static void main(String[] args){
        int [] num={ 1,4,2,3};
        int n=num.length;
        int sum1=3;
        int result=count(num,n-1,sum1);
        System.out.println(" the of count  is :"+ result);

    }
    public static int count(int[] arr,int index,int sum){
        if(index==0){
            if(sum==0 && arr[0]==0)
                return 2;
            if(sum==0 || sum==arr[0])
                return 1;
            return 0;

        }


        int notpick=count(arr,index,sum);
        int pick=0;
        if(arr[index]<=sum){
            pick=count(arr,index-1,sum-arr[index]);

        }
        return pick+notpick;
    }

}
