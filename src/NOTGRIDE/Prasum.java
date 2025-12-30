package NOTGRIDE;

public class Prasum {
    public static void main(String[] args) {
        int[] number={1,5,5,11,8};
        boolean result=canpartion(number);
        System.out.println(result);


    }

    public static boolean canpartion(int[] arr) {
        int totalsum = 0;
        for (int num : arr) {
            totalsum += num;
        }
        if (totalsum % 2 != 0) {
            return false;
        }

        int target = totalsum / 2;
        int n = arr.length;
        return ispartion(arr,n-1,target);
    }
    public static boolean ispartion(int[] arr,int index,int target){
        if(index==0){
            return arr[0]==target;
        }
        if(index<0 || target<0){
            return false;
        }

        boolean notake=ispartion(arr,index-1,target);
        boolean take=false;
        if(arr[index]<=target) {
            take = ispartion(arr, index - 1, target - arr[index]);

        }
        return take||notake;
    }

}
