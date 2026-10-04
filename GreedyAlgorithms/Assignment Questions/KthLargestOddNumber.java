public class KthLargestOddNumber {
    static int oddNumber(int l,int r,int k){
        int ans = 0;
        for (int i = r; i >= l; i--) {
            if (i % 2 != 0) {
                k--;
            }
            if (k == 0) {
                ans = i;
                break;
            }
        }
        return ans;
    }
    
    static int mathematicalMethod(int l, int r, int k) {

        if (l > r || k <= 0)
            return 0;

        int count = (r + 1) / 2 - (l / 2);

        if (k > count)
            return 0;

        int largestOdd = (r % 2 != 0) ? r : r - 1;

        return largestOdd - 2 * (k - 1);
    }
    public static void main(String[] args) {
        int l = -3 , r = 16 , k = 5;
        System.out.println(oddNumber(l, r, k));    
        System.out.println(mathematicalMethod(l, r, k));    
        }
    }

