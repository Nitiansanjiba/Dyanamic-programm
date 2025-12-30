package stringclass;

public class Substring {
    public static void main(String[] args){
        String st="abc";
        String str="src";
        int n=st.length();
        int m=str.length();
        int result=count(st.toCharArray(),str.toCharArray(),n-1,m-1);
        System.out.println(" the longest length of string is:"+ result);

    }
    public static int count(char[] st,char[] str,int i,int j ){
       if(i<0 || j<0) {
           return 0;
       }
       if(st[i]==str[j]){
           return 1+count(st,str,i-1,j-1);
       }
       else{
           return Math.max(count(st,str,i-1,j),count(st,str,i,j-1));
       }


    }

}
