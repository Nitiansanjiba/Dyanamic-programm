package NOTGRIDE;

public class Ksum {
    public static void main(String[] args) {
        int[] num={1,3,2,6};
        int n=num.length;
         boolean result=Search(num,n-1,13);
        System.out.println(result);

    }
     public static boolean Search (int[] arr,int index,int target){
         if (target == 0)
             return  true;
         if(index==0)
             return arr[0]==target;

         boolean notake=Search(arr,index-1,target);
         boolean take=false;
         if(target>=arr[index]){
             take=Search(arr,index-1,target-arr[index]);
         }
         return take || notake;

     }





}

