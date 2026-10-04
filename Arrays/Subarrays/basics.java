public class basics {
    static void printSubarrays(int[] arr) {
        int n = arr.length;
        for(int i = 0 ; i < n ; i++){
            for(int j = i ; j < n ; j++){
                for(int k = i ; k <= j ; k++){
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }

    static int countSubarrays(int[] arr) {
        int n = arr.length;
        int count = 0;
        for(int i = 0 ; i < n ; i++){
            for(int j = i ; j < n ; j++){
                count++;
            }
        }
        return count;
    }

    static void printSubarraySums(int[] arr) {
        int n = arr.length;
        for(int i = 0 ; i < n ; i++){
            for(int j = i ; j < n ; j++){
                int sum = 0;
                for(int k = i ; k <= j ; k++){
                    sum += arr[k];
                }
                System.out.println(sum);
            }   
        }
    }

    static int totalSumOfSubarrays(int[] arr) {
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                }
            }
        }
        return sum;
    }

    static int maxSubarrayBrute(int[] arr) {
        int n = arr.length;
        int max = 0;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i ; j < n; j++) {
                sum += arr[j];
                max = Math.max(max, sum);
            }
        }
        return max;
    }

    static int maxSubarrayKadane(int[] arr) {
        int n = arr.length;
        int currSum = 0 , max = Integer.MIN_VALUE;
        for(int i = 0 ; i < n ; i++){
            currSum += arr[i];
            max = Math.max(max, currSum);
            currSum = currSum < 0 ? 0 : currSum;
        }
        return max;

    }

    // int minSubarraySum(int[] arr) {

    // }

    // int longestPositiveSubarray(int[] arr) {

    // }

    // int maxSumSubarrayOfSizeK(int[] arr, int k) {

    // }

    // int countEvenSumSubarrays(int[] arr) {

    // }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };
        printSubarrays(arr);
        System.out.println(countSubarrays(arr));
        printSubarraySums(arr);
        System.out.println(totalSumOfSubarrays(arr));
        System.out.println(maxSubarrayBrute(arr));
        System.out.println(maxSubarrayKadane(arr));

    }
}
