import java.util.Arrays;

public class ChocolateDistribution {
    public static int findMinDiff(int arr[], int m) {
        Arrays.sort(arr);
        int n = arr.length;

        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i + m - 1 < n; i++) {
            int diff = arr[i + m - 1] - arr[i];
            minDiff = Math.min(minDiff, diff);
        }

        return minDiff;
    }
   
    public static void main(String[] args) {
        int[] arr = { 7, 3, 2, 4, 9, 12, 56 };
        int m = 3;

        System.out.println(findMinDiff(arr, m));
    }
}
