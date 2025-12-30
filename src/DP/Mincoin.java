package DP;

public class Mincoin {
    public static void main(String[] args){
        int[] num={3,5,3,5,1,};
        int n=num.length;
        int target=7;

        int result=Coin(num,n-1,target);
        if(result>=(int)1e9){
            System.out.println(" it is not possible to form  the target amount");
        }
        else{
            System.out.println(" the number of the coin are:"+ result);
        }

    }
    public static int Coin(int[] arr,int index,int target) {
        if (index == 0) {
            if(target%arr[0]==0){
                return target/arr[0];
            }
            else{
                return (int) 1e9;
            }


        }
        int notake=Coin(arr,index-1,target);
        int take= (int) 1e9;
        if(arr[index]<=target){
            take=1+Coin(arr,index,target-arr[index]);
        }
        return Math.min(take,notake);
    }


}
