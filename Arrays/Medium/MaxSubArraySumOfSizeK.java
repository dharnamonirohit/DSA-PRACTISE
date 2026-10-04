
public class MaxSubArraySumOfSizeK {

    public static int maxSubarraySum(int arr[],int k){
        int low = 0 , high = k-1 , sum = 0 , maxSum = Integer.MIN_VALUE;
        int n = arr.length;
        for(int i = low ; i <= high ; i++){
            sum += arr[i];
        }
        while(high < n){
            maxSum = Math.max(sum, maxSum);
            low++;
            high++;
            if(high == n) break;
            sum -= arr[low-1];
            sum += arr[high]; 
        }
        return maxSum;

    }
    public static void main(String[] args) {
        int[] arr = { 2, 1, 5, 1, 3, 2 };
        int k = 3;
        System.out.println(maxSubarraySum(arr, k));
    }
}
