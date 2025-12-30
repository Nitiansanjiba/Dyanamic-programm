package stringclass;

public class Editdistance {
    public static void main(String[] args){
        String s1="horse";
        String s2="rse";
        int n=s1.length();
        int m=s2.length();
        int result=Search(s1,s2,n-1,m-1);
        System.out.println(" the number of possible of edit:"+ result);

    }
    public static int Search(String s1,String s2,int i,int j){
        if(j<0)
            return i+1;
        if(i<0)
            return j+1;
        if(s1.charAt(i)==s2.charAt(j)){
            return Search(s1,s2,i-1,j-1);
        } else {
            int insert=Search(s1,s2,i,j-1);
            int delete=Search(s1,s2,i-1,j);
            int replace=Search(s1,s2,i-1,j-1);

     return 1+Math.min(insert,Math.min(delete,replace));
        }

    }
}


