package stringclass;

import java.util.Arrays;

public class Wildcard {
    public static void main(String[] args){
        String s1="ab*cd?as";
        String s2="abce";
        int n=s1.length();
        int m=s2.length();

        boolean result=Search(s1,s2,n-1,m-1);
        System.out.println("wildcard is :"+ result);

    }
    public static boolean Search(String s1,String s2,int i ,int j){
         if(i<0 && j<0)
             return true;
         if(i<0 && j>=0)
             return false;
         if(j<0){
             for (int k = 0; k <i ; k++) {
                 if(s1.charAt(k)!='*')

                     return false;
             }
             return true;


         }



         if(s1.charAt(i)==s2.charAt(j)||s1.charAt(i)=='?'){
             return Search(s1,s2,i-1,j-1);
         }
         if(s1.charAt(i)=='*'){
             return Search(s1,s2,i-1,j) || Search(s1,s2,i,j-1);
         }

         return false;
    }
}
