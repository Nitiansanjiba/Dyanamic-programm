package INFINITECOIN;

public class RODCUTTING {

       public static void main(String[] args){
           int[] value={7,6,2,8,1};
           int[] wt={2,4,3,6,1};
           int n=value.length;
           int weight=6;
           int result=cutting(n-1,6,value,wt);
           System.out.println("maximum cutting tree are :"+ result);


       }
       public static int cutting(int index,int capacity,int[] value,int[] wt){
           if(index==0) {
               if (wt[index] <= capacity) {
                   return (capacity/wt[0])*value[index];
               }
               else{
                   return 0;
               }
           }
               int notcut=cutting(index-1,capacity,value,wt);
               int cut=Integer.MIN_VALUE;
               if(wt[index]<=capacity){
                   cut=cutting(index,capacity-wt[index],value,wt);

               }
               return Math.max(cut,notcut);
           }
       }





