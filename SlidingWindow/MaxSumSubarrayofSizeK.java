public class MaxSumSubarrayofSizeK {
    public static int maxSubarraySum(int[] arr, int k) {
        // Code here
        // fixed size window
        int i = 0, j = 0;
        int sum = 0;

        for (j = 0; j < k; j++) {
            sum += arr[j];
        }
        int max = sum;
        while (j < arr.length) {
            sum -= arr[i];
            sum += arr[j];

            max = Math.max(max, sum);

            i++;
            j++;
        }
        return max;
    }

    public static int maxSubarraysum(int[] arr, int k) {
        // Code here
        // fixed size window
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int max = sum;

        for(int i = k ; i < arr.length ; i++){
            sum += arr[i];
            sum -= arr[i-k];

            max = Math.max(max, sum);
        }

        return max;
    }


    public static void main(String[] args) {
        int[] nums = {100 , 200 , 300 , 400};
        int ans = maxSubarraySum(nums,2);
        int answer = maxSubarraysum(nums, 2);
        System.out.println(ans);
        System.out.println(answer);

    }
}
