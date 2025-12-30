package Stock;

public class Besttimetobuyandsell {
    public static void main(String[] args) {
        int[] nums={4,2,7,5,9,10,3};
        int result=Search(nums);
        System.out.println("the best time buy and selling stock: "+ result);
    }

    public static int Search(int[] arr){
        int mini=arr[0];
        int profit=0;
        for (int i = 1; i <arr.length ; i++) {
            int cost=arr[i]-mini;
            profit=Math.max(cost,profit);
            mini=Math.min(arr[i],mini);

        }
        return profit;
    }

}