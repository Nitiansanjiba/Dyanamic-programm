package SubIncreasArr;

public class Subsequence {
    public static void main(String[] args) {
        int[] num = {4, 6, 8, 3};
        printSubsequence(num, 0, "");
    }

    public static void printSubsequence(int[] arr, int index, String current) {
        // Base case
        if (index == arr.length) {
            System.out.println(current.trim());
            return;
        }

        // Case 1: Include current element
        printSubsequence(arr, index + 1, current + arr[index] + " ");

        // Case 2: Exclude current element
        printSubsequence(arr, index + 1, current);
    }
}
