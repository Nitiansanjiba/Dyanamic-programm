package SubIncreasArr;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class BinarySubincrease {
    public static void main(String[] args){

        int[] nums = {5, 3, 7, 6, 2, 1, 8};
        int result=Search(nums);
        System.out.println(result);

    }
    public static int Search(int[] arr){
        if(arr.length==0){
             return 0;
        }
        List<Integer> temp=new ArrayList<>();
        for(int num:arr){
            int index= Collections.binarySearch(temp,num);
            if(index<0){
                index=-(index+1);
            }

            if(index==temp.size()){
                temp.add(num);
            }
            else{
                temp.set(index,num);
            }
        }
        return temp.size();

}
}

