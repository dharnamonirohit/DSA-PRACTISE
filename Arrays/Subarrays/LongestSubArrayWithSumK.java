import java.util.HashMap;

public class LongestSubArrayWithSumK {
    public static int longest(int arr[] , int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0 , max = 0;
        map.put(0, -1);
        for(int i = 0 ; i < arr.length ; i++){
            sum += arr[i];

            int c = sum - k;

            if(map.containsKey(c)){
                int len = i - map.get(c);
                max = Math.max(max, len);
            }

            //store the sum which occured earliest  , to get maximum size of subarray
            if(!map.containsKey(sum)){
                map.put(sum, i);
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] nums = {10, 5, 2, 7, 1, 9};
        int k = 15;

        int[] arr = {15, -2, 2, -8, 1, 7, 10, 23};
        int ki = 0;

        // Given an integer array nums of size n and an integer k, return the length of the longest non-empty contiguous subarray whose sum equals k. 
        // Return 0 if no such subarray exists.// The array may contain positive numbers, negative numbers, and zeros.

        System.out.println(longest(nums, k));
        System.out.println(longest(arr, ki));

        // nums = [1, -1, 5, -2, 3] , k = 3 
        // There are two possible indices for prefix sum 0:
        // - Index -1: subarray length = 4 - (-1) = 5
        // - Index 1: subarray length = 4 - 1 = 3
        // sp dont overwrite the existing sum with new indices.


    }
}
