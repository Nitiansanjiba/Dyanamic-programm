package Stock;

public class Bestsellingoptim {
    public static void main(String[] args){
        int[] nums={3,5,6,2,45,1,9};
        int n=nums.length;
        int buy=nums[0];

        int result=Search(nums,0,1);
        System.out.println(" the maximum profit is: " +  result);


    }
    public static int Search(int[] price,int index,int buy) {
        if (index==price.length) {
            return 0;

        }
        // 1-> buy;
        //0-> sell;
        int profit=0;
        if(buy==1){
            profit= Math.max(-price[index]+Search(price,index+1,0),Search(price,index+1,1)
            );
        }
        else{
            profit=Math.max(price[index]+Search(price,index+1,1),Search(price,index+1,0));
        }

return profit;
        }

    }
