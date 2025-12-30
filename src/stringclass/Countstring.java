package stringclass;

public class Countstring {
    public static void main(String[] args) {
        String s1 = "bagbaagag";
        String s2 = "bag";
        int n = s1.length();
        int m = s2.length();
        int result = Search(s1, s2, n - 1, m - 1);
        System.out.println(" the number of bag from on the given string:" + result);
    }

    public static int Search(String s1, String s2, int i, int j) {
        if (j < 0)
            return 1;
        if (i < 0)
            return 0;
        if (s1.charAt(i) == s2.charAt(j)) {
            return Search(s1, s2, i - 1, j - 1) + Search(s1, s2, i - 1, j);
        } else
        {
            return Search(s1, s2, i - 1, j);
        }

    }
}
