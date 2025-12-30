package SubIncreasArr;

public class Subsequw {
    public static void main(String[] args){
        int[] num={4,6,8,3,5,2,1};
       int result=Search(num,0,-1);
        System.out.println(result);

    }
    public static int Search(int[] arr, int index, int previndex){
        if(arr.length==index){

                return 0;
        }
        int ntake=Search(arr,index+1,previndex);
        int take=0;
        if(previndex==-1|| arr[index]>arr[previndex]){
            take=1+Search(arr,index+1,index);
        }
        return Math.max(take,ntake);
    }
}
